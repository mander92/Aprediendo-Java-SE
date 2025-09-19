import java.util.Scanner;



public class ConversionTipoDato {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);

        System.out.print("Escribe tu nombre: ");
        var nombre = consola.nextLine();

        System.out.print("Escribe tu edad: ");
        var edad = Integer.parseInt(consola.nextLine());

        System.out.print("hijo unico (true/false): " );
        var hijoUnico = Boolean.parseBoolean(consola.nextLine());

        String hijoUnicResultado;
        System.out.print("Bebida Favoria: ");
        var bebidaFavorita = consola.nextLine();
        System.out.print("Precio de tu bebida favorita: ");
        var precioBebidaFavorita = Float.parseFloat(consola.nextLine());

        if (hijoUnico){
            hijoUnicResultado = " Eres hijo unico, ";
        }else {
            hijoUnicResultado = " No eres hijo unico, ";
        }

        var resultado = "tu nombre es " + nombre + " , tienes " + edad + " años. " + hijoUnicResultado + " y tu bebida favorita es " + bebidaFavorita +  " con valor de "+ precioBebidaFavorita;
        System.out.println(resultado);

    }
}