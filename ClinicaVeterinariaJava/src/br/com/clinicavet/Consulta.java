package br.com.clinicavet;

public class Consulta extends Atendimento {
    private String status;

    public Consulta(String dataHora, String animalNome, String veterinarioCrmv, String observacoes, String status) {
        super(dataHora, animalNome, veterinarioCrmv, observacoes);
        setStatus(status);
    }
    public String getStatus() { return status; }
    public void setStatus(String status) {
        if (status == null || !java.util.Arrays.asList("Agendada", "Realizada", "Cancelada").contains(status.trim()))
            throw new IllegalArgumentException("Status inválido. Use Agendada, Realizada ou Cancelada.");
        this.status = status.trim();
    }
    @Override public String getTipo() { return "Consulta"; }
    @Override public String getIdentificador() { return getDataHora() + " — " + getAnimalNome(); }
}
