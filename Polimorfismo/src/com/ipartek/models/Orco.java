package com.ipartek.models;

import javax.swing.*;

public class Orco extends Humanoide {

    //no tiene atributos propios

    //constructor
    public Orco() {
    }

    public Orco(int fuerza, String nombre, int intelligencia) {
        super(fuerza, nombre, intelligencia);
    }

    //getters and setters


    //metodos propios


    //sobreescritura


    @Override
    public void tirarConArco() {
        JOptionPane.showMessageDialog(null,"Orco tirando faltal con arco");
    }
}
