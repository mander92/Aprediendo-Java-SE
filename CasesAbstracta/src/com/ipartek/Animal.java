package com.ipartek;

public class Animal {


    private int edad;


    /// ///////////////////////////////////

    public Animal(int edad) {
        this.edad = edad;
    }

    public Animal() {
    }


    /// ////////////////////////////////////


    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    /// /////////////////////////////////////


    public void emitirSonido(){
        System.out.println("Animal emitiendo sonido");
    }

    public void comer() {
        System.out.println("Animal comiendo");
    }


    /// ////////////////////////////////////////










    }


