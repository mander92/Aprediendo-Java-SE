package com.ipartek.wildcards;

import java.util.ArrayList;
import java.util.List;

public class Principal4 {

    public static void main(String[] args) {



        Imprimir.imprimirMensajeSimple("hola que tal");

        List<Persona> listaPersonas = new ArrayList<>();

        listaPersonas.add(new Persona("Pepito"));
        listaPersonas.add(new Persona("Juanito"));

        System.out.println("=============================================================");

        Imprimir.imprimirLista(listaPersonas);

        List<Musico> listaMusicos = new ArrayList<>();

        listaMusicos.add(new Musico("Juán Valdivia", "Guitarra"));
        listaMusicos.add(new Musico("Joaquín Cardiel","Bajo"));

        listaPersonas.add(new Musico("Pedro Andreu", "Batería"));


        /*List<List<Persona>> listado = new ArrayList<>();
        listado.add(listaMusicos);*/

        //Un Musico es Persona: donde me pidan una Persona puedo mandar un Musico (polimorfismo puro)
        //Un List<Musico> es un List<Persona>? la respuesta es NO. La herencia no funciona así en genenerics
        //Imprimir.imprimirLista(listaMusicos); ======================================SEGUIMOS AQUÍ


    }
}
