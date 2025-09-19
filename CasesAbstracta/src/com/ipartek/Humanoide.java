package com.ipartek;

public abstract class Humanoide {

    String nombre;
    int fuerza;
    int inteligencia;

    /// ///////////////

    public Humanoide(String nombre, int fuerza, int inteligencia) {
        this.nombre = nombre;
        this.fuerza = fuerza;
        this.inteligencia = inteligencia;
    }

    /// //////////////



    public abstract void tirarConArco();
    public abstract void cabalgar(Animal animal);

}

