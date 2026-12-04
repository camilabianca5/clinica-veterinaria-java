package br.com.clinicavet;

public class Veterinario extends Pessoa {
    private String crmv;
    private String especialidade;

    public Veterinario(String nome, String telefone, String email, String crmv, String especialidade) {
        super(nome, telefone, email);
        setCrmv(crmv);
        setEspecialidade(especialidade);
    }
    public String getCrmv() { return crmv; }
    public String getEspecialidade() { return especialidade; }
    public void setCrmv(String crmv) {
        if (crmv == null || crmv.trim().isEmpty()) throw new IllegalArgumentException("O CRMV é obrigatório.");
        this.crmv = crmv.trim();
    }
    public void setEspecialidade(String especialidade) {
        if (especialidade == null || especialidade.trim().isEmpty())
            throw new IllegalArgumentException("A especialidade é obrigatória.");
        this.especialidade = especialidade.trim();
    }
    @Override public String getIdentificador() { return crmv; }
    @Override public String toString() { return getNome() + " (" + crmv + ")"; }
}
