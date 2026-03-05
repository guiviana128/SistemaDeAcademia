package model;

public class Aluno { //dados dos alunos
    private String name;
    private String dataMatricula;
    private double peso;
    private double altura;
    private double cintura;
    private double bicipes;
    private double peitoral;
    private char sexo; //usado para armazenar um caractere


    public Aluno(String name, String dataMatricula, double peso, double altura, double cintura, double bicipes, double peitoral, char sexo) {
        this.name = name;
        this.dataMatricula = dataMatricula;
        this.peso = peso;
        this.altura = altura;
        this.cintura = cintura;
        this.bicipes = bicipes;
        this.peitoral = peitoral;
        this.sexo = sexo;
    }
    public Aluno ( String name, String dataMatricula, char sexo){ //utilizado para professor que realiza medição n tiver
        this.name = name;
        this.dataMatricula = dataMatricula;
        this.peso = 0;
        this.altura = 0;
        this.cintura = 0;
        this.bicipes = 0;
        this.peitoral = 0;
        this.sexo = sexo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(String dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getCintura() {
        return cintura;
    }

    public void setCintura(double cintura) {
        this.cintura = cintura;
    }

    public double getBicipes() {
        return bicipes;
    }

    public void setBicipes(double bicipes) {
        this.bicipes = bicipes;
    }

    public double getPeitoral() {
        return peitoral;
    }

    public void setPeitoral(double peitoral) {
        this.peitoral = peitoral;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "name='" + name + '\'' +
                ", dataMatricula='" + dataMatricula + '\'' +
                ", peso=" + peso +
                ", altura=" + altura +
                ", cintura=" + cintura +
                ", bicipes=" + bicipes +
                ", peitoral=" + peitoral +
                ", sexo=" + sexo +
                '}';
    }
}
