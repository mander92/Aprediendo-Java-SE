import java.util.Scanner;

public class Scan {

    public static void main(String[] args) {

        Scanner consola = new Scanner(System.in);
        System.out.println("Se le solicita introducir la información del siguiente libro.");
        System.out.print("Porporciona el nombre del libro: "); // No se escribe ln para que se ecriba el usuario en la misma linea
        var nombreLibro = consola.nextLine();
        System.out.print("Porporciona el nombre del autor: ");
        var nombreAutor = consola.nextLine();
        System.out.println( nombreLibro + " fue escrito por " + nombreAutor );

    }
}
