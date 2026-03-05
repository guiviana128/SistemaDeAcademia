package model;

public class Excercicio {
    private String nome;
    private int repetições;
    private int carga;

    public Excercicio(String nome, int repetições, int carga) {
        this.nome = nome;
        this.repetições = repetições;
        this.carga = carga;
    }

    public Excercicio (){

    }

    public Excercicio(String nome){ //informação que pode mudar em cada pessoa
        this.nome = nome;
        this.repetições = 0; //uma referencia proprio objeto atual
        this.carga = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getRepetições() {
        return repetições;
    }

    public void setRepetições(int repetições) {
        this.repetições = repetições;
    }

    public int getCarga() {
        return carga;
    }

    public void setCarga(int carga) {
        this.carga = carga;
    }

    @Override
    public String toString() {
        return "Excercicio{" +
                "nome='" + nome + '\'' +
                ", repetições=" + repetições +
                ", carga=" + carga +
                '}';
    }
}
