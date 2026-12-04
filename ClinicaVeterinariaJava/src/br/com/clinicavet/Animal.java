package br.com.clinicavet;

public class Animal implements Identificavel {
    private String nome, especie, raca, sexo, dataNascimento, tutorDocumento;

    public Animal(String nome, String especie, String raca, String sexo, String dataNascimento, String tutorDocumento) {
        setNome(nome); setEspecie(especie); setRaca(raca); setSexo(sexo);
        setDataNascimento(dataNascimento); setTutorDocumento(tutorDocumento);
    }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public String getSexo() { return sexo; }
    public String getDataNascimento() { return dataNascimento; }
    public String getTutorDocumento() { return tutorDocumento; }

    public void setNome(String v) { nome = obrigatorio(v, "O nome do animal é obrigatório."); }
    public void setEspecie(String v) { especie = obrigatorio(v, "A espécie é obrigatória."); }
    public void setRaca(String v) { raca = obrigatorio(v, "A raça é obrigatória. Use 'Não informada' se necessário."); }
    public void setSexo(String v) { sexo = obrigatorio(v, "O sexo é obrigatório."); }
    public void setDataNascimento(String v) { dataNascimento = obrigatorio(v, "A data de nascimento/idade é obrigatória."); }
    public void setTutorDocumento(String v) { tutorDocumento = obrigatorio(v, "Informe o documento de um tutor cadastrado."); }
    private String obrigatorio(String v, String msg) {
        if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException(msg);
        return v.trim();
    }
    @Override public String getIdentificador() { return nome + " — tutor: " + tutorDocumento; }
    @Override public String toString() { return nome; }
}
