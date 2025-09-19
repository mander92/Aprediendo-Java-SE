package senterncia_decision;

import java.util.Scanner;

public class NumeroMayor {


    public static void main(String[] args) {

        Scanner consola = new Scanner(System.in);

        System.out.print("Introduce el primer numero: ");
        int numero1 = consola.nextInt();

        System.out.print("Introduce el segundo numero: ");
        int numero2 = consola.nextInt();

        //en vez de usar una sentencia if-else usaremos el operador ternario
        System.out.println(numero1 > numero2 ? numero1 : numero2);

    }
}
