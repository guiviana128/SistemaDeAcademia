package MegaSena;

import model.Academia;
import model.Excercicio;

import java.util.ArrayList;

public class DTO {
    private ArrayList<Excercicio> exercicios;

    public DTO (){
exercicios = new ArrayList<>();



        Excercicio exercicio1 = new Excercicio();
        exercicios.add(exercicio1);

        Excercicio exercicio2 = new Excercicio();
        exercicios.add(exercicio2);

        Excercicio exercicio3 = new Excercicio();
        exercicios.add(exercicio3);

        Excercicio exercicio4 = new Excercicio();
        exercicios.add(exercicio4);



    }
    public ArrayList<Excercicio> getExercicios(){
        return exercicios;
    }
}
