package senterncia_decision;

import java.util.Scanner;

public class EstacionDelAnio {

    public static void main(String[] args) {

        Scanner consola = new Scanner(System.in);

        System.out.print("Introduce el número de mes (1-12): ");
        int mes = consola.nextInt();
        String estacion;

        if(mes == 1 || mes == 2 || mes == 12){
            estacion = "Invierno";
        } else if (mes == 3 || mes == 4 || mes == 5) {
            estacion = "Primavera";
        }else if (mes == 6 || mes == 7 || mes == 8) {
            estacion = "Verano";
        }else if (mes == 9 || mes == 10 || mes == 11) {
            estacion = "Otoño";
        }else {
            estacion = "numero incorrecto";
        }

        System.out.println("La estación es " + estacion);

    }
}
