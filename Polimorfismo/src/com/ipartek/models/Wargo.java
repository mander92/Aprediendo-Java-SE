package com.ipartek.models;

public class Wargo extends Animal{

    //No tiene atributos


//


    public Wargo() {
    }

    public Wargo(String nombre) {
        super(nombre);
    }

    @Override
    public void comer() {
        System.out.println("Comiendo como un Wargo");
    }
}





