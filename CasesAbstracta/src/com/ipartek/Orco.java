package com.ipartek;

public class Orco extends Humanoide{

    //No tiene argumentos

    /// /////////////////////////
    public Orco(String nombre, int fuerza, int inteligencia) {
        super(nombre, fuerza, inteligencia);
    }


    /// ////////////////////////




    /// //////////////////////////

    public void robar(){
        System.out.println("Orco robando");
    }

    /// ////////////////////////////

    @Override
    public void tirarConArco() {
        System.out.println("Orco tirando con arco fatal");
    }

    @Override
    public void cabalgar(Animal animal) {
        Wargo animal1 = (Wargo)animal;
        System.out.println("Cabalgando de manera poco habil a " + animal1.getNombre());
    }
}
