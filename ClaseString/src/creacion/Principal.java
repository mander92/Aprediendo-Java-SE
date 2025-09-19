package creacion;

public class Principal {

    public static void main(String[] args) {


        //creacion de objetos Strings de manera literal
        // La clase String es una "privilegiada" dentro de Java
        //Java nos permite crear objetos String sin la necesidad de un constructor explicito

        String miString = "Los Orcos";
        String miString2 = "tienen malas pulgas";

        //Los string se puede concatenar con el operador "+"

        String mensaje = miString + " " + miString2;

        System.out.println(mensaje);

        //Otra forma mas eficiente de concatenar es utilizando el metodo concat
        String mensaje2 = miString.concat(miString2);

        System.out.println(mensaje2);







    }




}
