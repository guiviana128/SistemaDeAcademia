package model;

import java.util.ArrayList;

public class Ficha {
    private Aluno aluno;
    private Personal personal;
    private ArrayList<Excercicio> excercicios; //Arrays list signfica uma lista de de elementos, o tamanho poder ser qualquer
    private String dataFim;

    public Ficha(Aluno aluno, Personal personal, ArrayList<Excercicio> excercicios, String dataFim) {
        this.aluno = aluno;
        this.personal = personal; // apos selecionar o constrturo, o usuario ira obrigatoriamente passar esses dados
        this.excercicios = new ArrayList<>();
        this.dataFim = dataFim;
    }

    public Ficha(Aluno aluno) {
        this.aluno = aluno;
        this.personal = null; //significa null
        this.excercicios = new ArrayList<>();
        this.dataFim = "";
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    public ArrayList<Excercicio> getExcercicios() {
        return excercicios;
    }

    public void setExcercicios(ArrayList<Excercicio> excercicios) {
        this.excercicios = excercicios;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        this.dataFim = dataFim;
    }

    public void adcionarExercicio(Excercicio excercicio){
        excercicios.add(excercicio);
    }
    public void removerExercicio (Excercicio excercicio) {
    }
}