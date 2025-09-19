package metodos;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;

public class Principal {


    public static void main(String[] args) {

        String hechizo = "abracadabra";
        String grupoHardRock = "Deep Purple";
        
        //Metodo Length
        int numeroDeCaracteres = hechizo.length();
        System.out.println("numeroDeCaracteres = " + numeroDeCaracteres);
        
        //Metodo toUpperCase 
        String hechizoMayuscula = grupoHardRock.toUpperCase();
        System.out.println("hechizoMayuscula = " + hechizoMayuscula);
        
        //Metodo toLowerCase 
        //Metodo que convierte en minuscula 
        String hechizoMinuscula = hechizo.toLowerCase();
        System.out.println("hechizoMinuscula = " + hechizoMinuscula);
        
        //Metodo substring 
        //Extrae una subcadena entre dos posiciones 
        //vamos a utilizar la primera sobrecarga 
        String subcadenaHechizo = hechizo.substring(1);
        System.out.println("subcadenaHechizo = " + subcadenaHechizo);
        String subcadenaHechizo2 = hechizo.substring(1,6);
        System.out.println("subcadenaHechizo2 = " + subcadenaHechizo2);

        //Metodo toCharArray
        //convierte un string en un Array de caracteres
        char[] caracteresDeHechizos = hechizo.toCharArray();
        System.out.println("caracteresDeHechizos = " + caracteresDeHechizos);
        
        //Metodo concat
        //Es una forma mas eficiente de concatenar Srings como altenativa de utilizacion del signo "+"
        String resultado = grupoHardRock.concat(hechizo);
        System.out.println("resultado = " + resultado);

        //Metodo trim
        //Limpia espacios en blanco delante y detras de una cadena
        String pelicula = "                 dune              ";
        String peliculaLimpia = pelicula.trim();
        System.out.println("peliculaLimpia = " + peliculaLimpia);

        //Metodo split
        //Separa un cadena en varias subcadenas
        String peliculaLarga = "Lo que el viento se llevo";

        String[] resultado2 = peliculaLarga.split(" ");
        System.out.println(Arrays.toString(resultado2));


        
        
        
    }
}
