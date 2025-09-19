package com.ipartek.models;

public class Caballo extends Animal {

    public Caballo(){

    }

    public Caballo(String nombre) {
        super(nombre);
    }

    public void metodoCaballo (){
        System.out.println("CORRER");
    }

    @Override
    public void comer() {
        System.out.println("Comiendo hierva como un caballo");
    }
}
