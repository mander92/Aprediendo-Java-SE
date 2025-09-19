package SentenciaSwitch;

import java.util.Scanner;

public class DiaDeLaSemana {

    public static void main(String[] args) {

        Scanner consola = new Scanner(System.in);

        System.out.print("Introduce el día de la semana (1-7): ");

        int dia = consola.nextInt();

        String diaSemana;

        switch (dia){
            case 1 -> diaSemana = "Lunes";
            case 2 -> diaSemana = "Martes";
            case 3 -> diaSemana = "Miércoles";
            case 4 -> diaSemana = "Jueves";
            case 5 -> diaSemana = "Viernes";
            case 6 -> diaSemana = "Sábado";
            case 7 -> diaSemana = "Domingo";
            default -> diaSemana = "Introduce un número correcto";
        }

        System.out.println("El día de la semana es " + diaSemana);

    }
}