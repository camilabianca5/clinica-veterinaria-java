package br.com.clinicavet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/** Ponto de entrada e interface gráfica Swing do sistema. */
public class Main {
    private static final ClinicaService service = new ClinicaService();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) { }
            new Main().mostrar();
        });
    }

    private void mostrar() {
        JFrame frame = new JFrame("VetCare — Gestão de Clínica Veterinária");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1050, 620);
        frame.setLocationRelativeTo(null);
        JLabel titulo = new JLabel("  VetCare | Sistema de Gestão para Clínica Veterinária");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(14, 10, 14, 10));
        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Tutores", painelTutores());
        abas.addTab("Veterinários", painelVeterinarios());
        abas.addTab("Animais", painelAnimais());
        abas.addTab("Consultas / Histórico", painelConsultas());
        frame.add(titulo, BorderLayout.NORTH);
        frame.add(abas, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private JPanel painelTutores() {
        return criarPainel(new String[]{"Documento", "Nome", "Telefone", "E-mail"},
            () -> service.getTutores().stream().map(t -> new Object[]{t.getDocumento(),t.getNome(),t.getTelefone(),t.getEmail()}).toList(),
            f -> service.adicionarTutor(new Tutor(f[1],f[2],f[3],f[0])),
            (i,f) -> service.atualizarTutor(service.getTutores().get(i), new Tutor(f[1],f[2],f[3],f[0])),
            i -> service.excluirTutor(service.getTutores().get(i)),
            new String[]{"Documento/CPF", "Nome completo", "Telefone", "E-mail"});
    }

    private JPanel painelVeterinarios() {
        return criarPainel(new String[]{"CRMV", "Nome", "Telefone", "E-mail", "Especialidade"},
            () -> service.getVeterinarios().stream().map(v -> new Object[]{v.getCrmv(),v.getNome(),v.getTelefone(),v.getEmail(),v.getEspecialidade()}).toList(),
            f -> service.adicionarVeterinario(new Veterinario(f[1],f[2],f[3],f[0],f[4])),
            (i,f) -> service.atualizarVeterinario(service.getVeterinarios().get(i), new Veterinario(f[1],f[2],f[3],f[0],f[4])),
            i -> service.excluirVeterinario(service.getVeterinarios().get(i)),
            new String[]{"CRMV", "Nome completo", "Telefone", "E-mail", "Especialidade"});
    }

    private JPanel painelAnimais() {
        return criarPainel(new String[]{"Nome", "Espécie", "Raça", "Sexo", "Nascimento/idade", "Documento do tutor"},
            () -> service.getAnimais().stream().map(a -> new Object[]{a.getNome(),a.getEspecie(),a.getRaca(),a.getSexo(),a.getDataNascimento(),a.getTutorDocumento()}).toList(),
            f -> service.adicionarAnimal(new Animal(f[0],f[1],f[2],f[3],f[4],f[5])),
            (i,f) -> service.atualizarAnimal(service.getAnimais().get(i), new Animal(f[0],f[1],f[2],f[3],f[4],f[5])),
            i -> service.excluirAnimal(service.getAnimais().get(i)),
            new String[]{"Nome do animal", "Espécie", "Raça", "Sexo", "Data de nascimento ou idade", "Documento de tutor já cadastrado"});
    }

    private JPanel painelConsultas() {
        return criarPainel(new String[]{"Data e hora", "Animal", "CRMV veterinário", "Observações / atendimento", "Status"},
            () -> service.getConsultas().stream().map(c -> new Object[]{c.getDataHora(),c.getAnimalNome(),c.getVeterinarioCrmv(),c.getObservacoes(),c.getStatus()}).toList(),
            f -> service.adicionarConsulta(new Consulta(f[0],f[1],f[2],f[3],f[4])),
            (i,f) -> service.atualizarConsulta(service.getConsultas().get(i), new Consulta(f[0],f[1],f[2],f[3],f[4])),
            i -> service.excluirConsulta(service.getConsultas().get(i)),
            new String[]{"Data e hora (ex.: 10/12/2026 14:30)", "Nome de animal cadastrado", "CRMV de veterinário cadastrado", "Descrição, diagnóstico ou tratamento", "Status: Agendada, Realizada ou Cancelada"});
    }

    @FunctionalInterface interface Linhas { List<Object[]> obter(); }
    @FunctionalInterface interface Criar { void executar(String[] campos); }
    @FunctionalInterface interface Editar { void executar(int indice, String[] campos); }
    @FunctionalInterface interface Excluir { void executar(int indice); }

    private JPanel criarPainel(String[] colunas, Linhas linhas, Criar criar, Editar editar, Excluir excluir, String[] rotulos) {
        JPanel painel = new JPanel(new BorderLayout(8,8));
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabela = new JTable(modelo);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setAutoCreateRowSorter(true);
        Runnable atualizar = () -> {
            modelo.setRowCount(0);
            for (Object[] linha : linhas.obter()) modelo.addRow(linha);
        };
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton adicionar = new JButton("Cadastrar");
        JButton alterar = new JButton("Editar selecionado");
        JButton remover = new JButton("Excluir selecionado");
        JButton atualizarBtn = new JButton("Atualizar lista");
        botoes.add(adicionar); botoes.add(alterar); botoes.add(remover); botoes.add(atualizarBtn);
        adicionar.addActionListener(e -> {
            String[] valores = formulario(rotulos, null);
            if (valores != null) executarSeguro(() -> criar.executar(valores), atualizar);
        });
        alterar.addActionListener(e -> {
            int view = tabela.getSelectedRow();
            if (view < 0) { aviso("Selecione um registro para editar."); return; }
            int indice = tabela.convertRowIndexToModel(view);
            Object[] atual = linhas.obter().get(indice);
            String[] valores = new String[atual.length];
            for (int j=0;j<atual.length;j++) valores[j] = String.valueOf(atual[j]);
            String[] novos = formulario(rotulos, valores);
            if (novos != null) executarSeguro(() -> editar.executar(indice, novos), atualizar);
        });
        remover.addActionListener(e -> {
            int view = tabela.getSelectedRow();
            if (view < 0) { aviso("Selecione um registro para excluir."); return; }
            int indice = tabela.convertRowIndexToModel(view);
            if (JOptionPane.showConfirmDialog(painel, "Confirma a exclusão deste registro?", "Confirmar exclusão", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                executarSeguro(() -> excluir.executar(indice), atualizar);
        });
        atualizarBtn.addActionListener(e -> atualizar.run());
        painel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);
        atualizar.run();
        return painel;
    }

    private String[] formulario(String[] rotulos, String[] valores) {
        JTextField[] campos = new JTextField[rotulos.length];
        JPanel form = new JPanel(new GridLayout(rotulos.length, 2, 8, 8));
        for (int i=0;i<rotulos.length;i++) {
            form.add(new JLabel(rotulos[i] + ":"));
            campos[i] = new JTextField(valores == null ? "" : valores[i], 22);
            form.add(campos[i]);
        }
        while (true) {
            int resultado = JOptionPane.showConfirmDialog(null, form, valores == null ? "Novo cadastro" : "Editar cadastro",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (resultado != JOptionPane.OK_OPTION) return null;
            String[] resposta = new String[campos.length];
            for (int i=0;i<campos.length;i++) resposta[i] = campos[i].getText().trim();
            return resposta;
        }
    }

    private void executarSeguro(Runnable acao, Runnable atualizar) {
        try {
            acao.run();
            atualizar.run();
            JOptionPane.showMessageDialog(null, "Operação realizada com sucesso.", "VetCare", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Verifique os dados", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Não foi possível concluir a operação: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aviso(String mensagem) {
        JOptionPane.showMessageDialog(null, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}
