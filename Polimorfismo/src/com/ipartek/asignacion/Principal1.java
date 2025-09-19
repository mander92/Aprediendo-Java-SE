package com.ipartek.asignacion;

import com.ipartek.models.Animal;
import com.ipartek.models.Caballo;
import com.ipartek.models.Orco;

public class Principal1 {


    public static void main(String[] args) {


        //Polimorfismo de asignacion
        Animal furia = new Caballo();
        Caballo niebla = new Caballo("Niebla");

        niebla.metodoCaballo();

        Orco urk = new Orco();
        String elnombre = urk.getNombre();
        System.out.println("nombre: " + elnombre);

        urk.tirarConArco();

        Orco grok = new Orco(7,"grok", 5);













    }
}
