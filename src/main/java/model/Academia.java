package model;

import java.util.ArrayList;

public class Academia {
    private String nome;
    private String localização;
    private String whatsapp;
    private String instagram;
    private ArrayList<Personal> personals;
    private ArrayList<Aluno> alunos;
    private ArrayList<Excercicio> exercicios;
    private ArrayList<Ficha> fichas;

    public Academia(String nome) {
        this.nome = nome;
        this.localização = "";
        this.whatsapp = "";
        this.instagram = "";
        this.personals = new ArrayList<>(); // o que é um coleção precisa inicializar ela ent ex
        this.alunos = new ArrayList<>();
        this.exercicios = new ArrayList<>();
        this.fichas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalização() {
        return localização;
    }

    public void setLocalização(String localização) {
        this.localização = localização;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getInstagram() {
        return instagram;
    }

    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    public ArrayList<Personal> getPersonals() {
        return personals;
    }

    public void setPersonals(ArrayList<Personal> personals) {
        this.personals = personals;
    }

    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(ArrayList<Aluno> alunos) {
        this.alunos = alunos;
    }

    public ArrayList<Excercicio> getExercicios() {
        return exercicios;
    }

    public void setExercicios(ArrayList<Excercicio> exercicios) {
        this.exercicios = exercicios;
    }

    public ArrayList<Ficha> getFichas() {
        return fichas;
    }

    public void setFichas(ArrayList<Ficha> fichas) {
        this.fichas = fichas;
    }
    public void addAluno(Aluno aluno){
        alunos.add(aluno);
    }
    public void addExercicio(Excercicio execicio){
        exercicios.add(execicio);
    }
    public void addPersonal( Personal personal){
        personals.add(personal);
    }
    public void addFicha ( Ficha ficha){
        fichas.add(ficha);
    }
    public void removerAluno(Aluno aluno){
        alunos.remove(aluno);
    }
    public void removerExercicio(Excercicio excercicio){
        exercicios.remove(excercicio);
    }
    public void removerPersonal(Personal personal){
        personals.remove(personal);
    }
    public void removerFichas(Ficha ficha){
        fichas.remove(fichas);
    }

    @Override
    public String toString() {
        return "Academia{" +
                "nome='" + nome + '\'' +
                ", localização='" + localização + '\'' +
                ", whatsapp='" + whatsapp + '\'' +
                ", instagram='" + instagram + '\'' +
                ", personals=" + personals +
                ", alunos=" + alunos +
                ", exercicios=" + exercicios +
                ", fichas=" + fichas +
                '}';
    }
}
