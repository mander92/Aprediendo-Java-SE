package SentenciaSwitch;

import java.util.Scanner;

public class EstacionDelAnioConSwitch {

    public static void main(String[] args) {

        Scanner consola = new Scanner(System.in);

        System.out.print("Introduce el número de mes (1-12): ");
        int mes = consola.nextInt();
        String estacion;

        switch (mes){
            case 1: case 2: case 12:
                estacion = "Invierno";
                break;
            case 3: case 4: case 5:
                estacion = "Primavera";
                break;
            case 6: case 7: case 8:
                estacion = "Verano";
                break;
            case 9: case 10: case 11:
                estacion = "Otoño";
                break;
            default:
                estacion = "Introduce un número correcto";
        }

        System.out.println("La estación es " + estacion);

    }
}

