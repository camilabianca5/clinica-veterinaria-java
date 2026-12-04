package br.com.clinicavet;

/** Classe abstrata para permitir diferentes tipos de atendimento no futuro. */
public abstract class Atendimento implements Identificavel {
    private String dataHora;
    private String animalNome;
    private String veterinarioCrmv;
    private String observacoes;

    protected Atendimento(String dataHora, String animalNome, String veterinarioCrmv, String observacoes) {
        setDataHora(dataHora); setAnimalNome(animalNome); setVeterinarioCrmv(veterinarioCrmv); setObservacoes(observacoes);
    }
    public String getDataHora() { return dataHora; }
    public String getAnimalNome() { return animalNome; }
    public String getVeterinarioCrmv() { return veterinarioCrmv; }
    public String getObservacoes() { return observacoes; }
    public void setDataHora(String v) { dataHora = obrigatorio(v, "A data e o horário são obrigatórios."); }
    public void setAnimalNome(String v) { animalNome = obrigatorio(v, "Selecione/informe um animal cadastrado."); }
    public void setVeterinarioCrmv(String v) { veterinarioCrmv = obrigatorio(v, "Selecione/informe um veterinário cadastrado."); }
    public void setObservacoes(String v) { observacoes = obrigatorio(v, "As observações/descrição são obrigatórias."); }
    private String obrigatorio(String v, String msg) {
        if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException(msg);
        return v.trim();
    }
    public abstract String getTipo();
}
