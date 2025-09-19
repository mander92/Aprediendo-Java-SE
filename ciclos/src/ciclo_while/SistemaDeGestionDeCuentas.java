package ciclo_while;

import java.util.Scanner;

public class SistemaDeGestionDeCuentas {


    public static void main(String[] args) {

        boolean bandera = true;

        while(bandera){

            Scanner consola = new Scanner(System.in);
            System.out.println("***** SISTEMA DE GESTION DE CUENTAS *****");
            System.out.println("Menu:"+"\n"+"1. Crear cuenta"+"\n"+"2. Eliminar cuenta"+"\n"+"3. Salir");
            System.out.println("Escoge una opción");

            int opcion = consola.nextInt();

            if (opcion == 1){
                System.out.println("Cuenta creada con exito");
            } else if (opcion == 2) {
                System.out.println("Cuenta eliminada con exito");
            }else if (opcion == 3) {
                System.out.println("saliendo...");
                bandera = false;
            }else{
                System.out.println("Introduce una opción correcta");
            }
        }
    }
}
