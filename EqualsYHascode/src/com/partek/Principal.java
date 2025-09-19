package com.partek;

public class Principal {

    public static void main(String[] args) {

        Perro fifi = new Perro("Fifí", "Azul", "Blanco");
        Perro fifi2 = new Perro("Fifí", "Azul", "Blanco");


        String resultado = fifi == fifi2? "son iguales": "son diferentes";
        System.out.println("resultado = " + resultado);

        System.out.println("El identityHascode de fifi es: " + System.identityHashCode(fifi));
        System.out.println("El identityHascode de fifi es: " + System.identityHashCode(fifi2));

        String resultado2 = fifi.equals(fifi2)? "son iguales": "son diferentes";
        System.out.println(resultado2);







    }
}
