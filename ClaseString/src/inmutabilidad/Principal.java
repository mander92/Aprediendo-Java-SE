package inmutabilidad;

public class Principal {

    public static void main(String[] args) {

        //Una clase es inmutable cuando sus objetos no puede modificarse
        //Es el caso de la clase String
        //Vamos a demostrar la inmutabilidad de la clase String en Java

        String parrafo = "Los Hobbits";
        System.out.println("El indentutyHascode de parrafo es: " + System.identityHashCode(parrafo));

        String parrafo2 = parrafo;
        parrafo = "Desayuna dos veces";


        System.out.println("El indentutyHascode de parrafo es: " + System.identityHashCode(parrafo));
        System.out.println("El indentutyHascode de parrafo es: " + System.identityHashCode(parrafo2));

    }



}
