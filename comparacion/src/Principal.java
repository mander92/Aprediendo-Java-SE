public class Principal {

    public static void main(String[] args) {


        String miArbol = new String("arbol");
        String miArbol2 = new String("arbol");

        System.out.println("El indentityHascode de miString es: " + System.identityHashCode(miArbol));
        System.out.println("El indentityHascode de miString2 es: " + System.identityHashCode(miArbol2));

        if (miArbol.equals(miArbol2)){//esta comparando el identityHascode del objeto tambien, el cual no es igual.
            System.out.println("son iguales");
        }else {
            System.out.println("son diferentes");
        }


    }




}
