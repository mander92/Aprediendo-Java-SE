package com.ipartek;

public class ElfoOscuro extends Elfo{

    //No tiene atributos propios

    /// ///////////////////////////
    public ElfoOscuro(String nombre, int fuerza, int inteligencia) {
        super(nombre, fuerza, inteligencia);
    }

    /// /////////////////////////

    public void haverMagiaNegra(){

        System.out.println("Elfo Oscuro haciendo magia negra");

    }



    @Override
    public void imponerManos() {

    }
}
