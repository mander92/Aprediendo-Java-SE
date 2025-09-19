package senterncia_decision;

import java.util.Scanner;

public class AsistirAlJuego {
    public static void main(String[] args) {


        Scanner consola = new Scanner(System.in);
        System.out.print("Está Sergio de vacaciones? ");
        boolean diaDescanso = consola.nextBoolean();
        System.out.print("Está Sergio de descanso? ");
        boolean vacaciones = consola.nextBoolean();

        if(diaDescanso || vacaciones){
            System.out.println("Sergio puede asistir al juego de Mateo...");

        }else {
            System.out.println("Sergio esta ocupado, no puede ir al juego...");
        }
    }
}