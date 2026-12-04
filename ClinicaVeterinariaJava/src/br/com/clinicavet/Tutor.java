package br.com.clinicavet;

public class Tutor extends Pessoa {
    private String documento;

    public Tutor(String nome, String telefone, String email, String documento) {
        super(nome, telefone, email);
        setDocumento(documento);
    }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) {
        if (documento == null || documento.trim().isEmpty())
            throw new IllegalArgumentException("O CPF/documento do tutor é obrigatório.");
        this.documento = documento.trim();
    }
    @Override public String getIdentificador() { return documento; }
    @Override public String toString() { return getNome() + " (" + documento + ")"; }
}
