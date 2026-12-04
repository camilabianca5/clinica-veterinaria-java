package br.com.clinicavet;

/** Classe abstrata que reúne os dados comuns às pessoas da clínica. */
public abstract class Pessoa implements Identificavel {
    private String nome;
    private String telefone;
    private String email;

    protected Pessoa(String nome, String telefone, String email) {
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("O nome é obrigatório.");
        this.nome = nome.trim();
    }
    public void setTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) throw new IllegalArgumentException("O telefone é obrigatório.");
        this.telefone = telefone.trim();
    }
    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.trim().startsWith("@") || email.trim().endsWith("@"))
            throw new IllegalArgumentException("Informe um e-mail válido.");
        this.email = email.trim();
    }
}
