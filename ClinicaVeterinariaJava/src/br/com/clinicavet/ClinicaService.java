package br.com.clinicavet;

import java.util.ArrayList;
import java.util.List;

/** Camada simples de regras e armazenamento em memória. */
public class ClinicaService {
    private final List<Tutor> tutores = new ArrayList<>();
    private final List<Veterinario> veterinarios = new ArrayList<>();
    private final List<Animal> animais = new ArrayList<>();
    private final List<Consulta> consultas = new ArrayList<>();

    public List<Tutor> getTutores() { return new ArrayList<>(tutores); }
    public List<Veterinario> getVeterinarios() { return new ArrayList<>(veterinarios); }
    public List<Animal> getAnimais() { return new ArrayList<>(animais); }
    public List<Consulta> getConsultas() { return new ArrayList<>(consultas); }

    public void adicionarTutor(Tutor v) { unico(tutores.stream().anyMatch(x -> x.getDocumento().equalsIgnoreCase(v.getDocumento())), "Já existe tutor com esse documento."); tutores.add(v); }
    public void atualizarTutor(Tutor antigo, Tutor novo) {
        if (tutores.stream().anyMatch(x -> x != antigo && x.getDocumento().equalsIgnoreCase(novo.getDocumento()))) throw new IllegalArgumentException("Já existe tutor com esse documento.");
        antigo.setNome(novo.getNome()); antigo.setTelefone(novo.getTelefone()); antigo.setEmail(novo.getEmail()); antigo.setDocumento(novo.getDocumento());
    }
    public void excluirTutor(Tutor v) {
        if (animais.stream().anyMatch(a -> a.getTutorDocumento().equalsIgnoreCase(v.getDocumento()))) throw new IllegalArgumentException("Não é possível excluir: há animais vinculados a este tutor.");
        tutores.remove(v);
    }

    public void adicionarVeterinario(Veterinario v) { unico(veterinarios.stream().anyMatch(x -> x.getCrmv().equalsIgnoreCase(v.getCrmv())), "Já existe veterinário com esse CRMV."); veterinarios.add(v); }
    public void atualizarVeterinario(Veterinario antigo, Veterinario novo) {
        if (veterinarios.stream().anyMatch(x -> x != antigo && x.getCrmv().equalsIgnoreCase(novo.getCrmv()))) throw new IllegalArgumentException("Já existe veterinário com esse CRMV.");
        antigo.setNome(novo.getNome()); antigo.setTelefone(novo.getTelefone()); antigo.setEmail(novo.getEmail()); antigo.setCrmv(novo.getCrmv()); antigo.setEspecialidade(novo.getEspecialidade());
    }
    public void excluirVeterinario(Veterinario v) {
        if (consultas.stream().anyMatch(c -> c.getVeterinarioCrmv().equalsIgnoreCase(v.getCrmv()))) throw new IllegalArgumentException("Não é possível excluir: há consultas vinculadas a este veterinário.");
        veterinarios.remove(v);
    }

    public void adicionarAnimal(Animal v) { validarTutor(v.getTutorDocumento()); animais.add(v); }
    public void atualizarAnimal(Animal antigo, Animal novo) {
        validarTutor(novo.getTutorDocumento());
        antigo.setNome(novo.getNome()); antigo.setEspecie(novo.getEspecie()); antigo.setRaca(novo.getRaca()); antigo.setSexo(novo.getSexo()); antigo.setDataNascimento(novo.getDataNascimento()); antigo.setTutorDocumento(novo.getTutorDocumento());
    }
    public void excluirAnimal(Animal v) {
        if (consultas.stream().anyMatch(c -> c.getAnimalNome().equalsIgnoreCase(v.getNome()))) throw new IllegalArgumentException("Não é possível excluir: há consultas no histórico deste animal.");
        animais.remove(v);
    }

    public void adicionarConsulta(Consulta v) { validarAnimal(v.getAnimalNome()); validarVeterinario(v.getVeterinarioCrmv()); consultas.add(v); }
    public void atualizarConsulta(Consulta antigo, Consulta novo) {
        validarAnimal(novo.getAnimalNome()); validarVeterinario(novo.getVeterinarioCrmv());
        antigo.setDataHora(novo.getDataHora()); antigo.setAnimalNome(novo.getAnimalNome()); antigo.setVeterinarioCrmv(novo.getVeterinarioCrmv()); antigo.setObservacoes(novo.getObservacoes()); antigo.setStatus(novo.getStatus());
    }
    public void excluirConsulta(Consulta v) { consultas.remove(v); }

    private void validarTutor(String doc) {
        if (tutores.stream().noneMatch(t -> t.getDocumento().equalsIgnoreCase(doc))) throw new IllegalArgumentException("Tutor não cadastrado. Cadastre o tutor antes do animal.");
    }
    private void validarAnimal(String nome) {
        if (animais.stream().noneMatch(a -> a.getNome().equalsIgnoreCase(nome))) throw new IllegalArgumentException("Animal não cadastrado. Cadastre o animal antes da consulta.");
    }
    private void validarVeterinario(String crmv) {
        if (veterinarios.stream().noneMatch(v -> v.getCrmv().equalsIgnoreCase(crmv))) throw new IllegalArgumentException("Veterinário não cadastrado. Cadastre o veterinário antes da consulta.");
    }
    private void unico(boolean existe, String msg) { if (existe) throw new IllegalArgumentException(msg); }
}
