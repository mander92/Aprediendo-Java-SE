package senterncia_decision;

import java.util.Scanner;

public class SentenciaDecision {


    public static void main(String[] args) {

        String cadena1 = "juan";
        String cadena2 = "juan";
        Scanner consola = new Scanner(System.in);
        System.out.print("proporciona una cadena: ");
        String cadena3 = consola.nextLine();
        System.out.println("has introducido: " + cadena3);

        if(cadena1 == cadena2){
            System.out.println("Las cadenas son iguales en referencia de memoria");
        }else{
            System.out.println("Las cadenas nos son iguales en referencia de memoria");
        }

        if(cadena1.equalsIgnoreCase(cadena3)){
            System.out.println("Las cadenas son iguales en contenido");
        }else{
            System.out.println("Las cadenas nos son iguales en contenido");
        }






    }
}
