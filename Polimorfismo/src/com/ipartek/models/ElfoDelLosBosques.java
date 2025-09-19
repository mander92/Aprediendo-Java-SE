package com.ipartek.models;

import javax.swing.*;

public class ElfoDelLosBosques extends Elfo{

    //

    //


    public ElfoDelLosBosques() {
    }

    public ElfoDelLosBosques(int fuerza, String nombre, int intelligencia) {
        super(fuerza, nombre, intelligencia);
    }

    //

    //
    public void hablarConAnimales(){
        JOptionPane.showMessageDialog(null, "Elfo de los bosques habladno con animales");
    }

    //sobreescritura

    @Override
    public void tirarConArco() {
        JOptionPane.showMessageDialog(null,"Elfo de los bosques tiradno brillantemente con arco");

    }

    @Override
    public void fabricarLembas() {
        JOptionPane.showMessageDialog(null, "Eflo de los bosques fabricando Lembas muy rico");
    }

    @Override
    public String toString() {
        return "nombre: " + this.getNombre() + " - " + this.getFuerza() + " - " + this.getIntelligencia();
    }
}
