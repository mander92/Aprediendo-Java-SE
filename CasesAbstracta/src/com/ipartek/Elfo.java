package com.ipartek;

public abstract class Elfo extends Humanoide {

    // No tiene atributos propios


    /// /////////////////////////////////
    public Elfo(String nombre, int fuerza, int inteligencia) {
        super(nombre, fuerza, inteligencia);
    }
    ///////////////////////////////////////



    /// /////////////////////////////////////

    public void fabrivarLembas(){
        System.out.println("com.ipartek.Elfo fabricandoLembas");
    }

    public abstract void imponerManos();

    /// //////////////////////////////////////

    @Override
    public void tirarConArco() {
        System.out.println("Tira bien");
    }

    @Override
    public void cabalgar(Animal animal) {
        Caballo caballo = (Caballo)animal;
        System.out.println("Cabalgando muy bien a" + caballo.getNombre());
    }
}
