package senterncia_decision;

import java.util.Scanner;

public class CualEsTuUsuario {

    public static void main(String[] args) {

        //Revisamos si el usuario y password son correctos
        /// ////////////////////////////////////////////////////////////////////////

        //Pimero pedimos los datos al usuario

        Scanner consola = new Scanner(System.in);
        System.out.println("Escribe tu nombre de usuario: ");
        String usuario = consola.nextLine();
        System.out.println("Escribe tu contraseña: ");
        String contrasenia = consola.nextLine();

        //fingimos que estos datos son los que debemos de compararlo con la base de datos

        String userAdmin = "admin";
        String userPassword = "123";

        //finalmente hacemos la ectructura de control

        if(userAdmin.equalsIgnoreCase(usuario) && userPassword.equalsIgnoreCase(contrasenia)){
            System.out.println("has hecho loggin correctamente");
        } else if (!userAdmin.equalsIgnoreCase(usuario)) {
            System.out.println("El usuario es incorrecto");
        }else if (!userPassword.equalsIgnoreCase(contrasenia)) {
            System.out.println("La contraseña es incorrecta");
        }else {
            System.out.println("Usuario y contraseña incorrectos");
        }
    }






}
