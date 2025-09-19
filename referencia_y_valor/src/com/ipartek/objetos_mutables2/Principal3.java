package com.ipartek.objetos_mutables2;

import java.util.ArrayList;
import java.util.List;

public class Principal3 {
    public static void main(String[] args) {

        Object ArrayList;
        List<Persona> personas = new ArrayList<>();

        System.out.println("Esta lista de personas esta vacia? " + personas.isEmpty());

        miMetodo(personas);





    }

    public static void miMetodo(List<Persona> lasPersonas){
        System.out.println("Está lasPersonas vacio al entrar en el metodo" + lasPersonas.isEmpty());

        lasPersonas = new ArrayList<>();

        Persona manolito = new Persona("Manolito");

        lasPersonas.add(manolito);

        System.out.println("Las personas "+ lasPersonas);


    }
}
