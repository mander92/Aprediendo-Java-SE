package com.ipartek.models;

import javax.swing.*;

public class Elfo extends Humanoide{

    // no tiene atributos

    //contructores

    public Elfo() {
    }

    public Elfo(int fuerza, String nombre, int intelligencia) {
        super(fuerza, nombre, intelligencia);
    }

    //getter and setters

    //metodos propios

    public void fabricarLembas(){
        JOptionPane.showMessageDialog(null, "Elfo fabricando Lembas");
    }
}
