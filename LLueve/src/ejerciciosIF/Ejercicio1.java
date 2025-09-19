package ejerciciosIF;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        System.out.println("Porporcioan un numero en la consola: ");

        int numero = Integer.parseInt(consola.nextLine());

        if(numero > 0){
            System.out.println("Es positivo: " + numero);
        } else if (numero < 0 ) {
            System.out.println("numero es negativo: " + numero);
        }else{
            System.out.println("El número es 0");
        }
    }
}
