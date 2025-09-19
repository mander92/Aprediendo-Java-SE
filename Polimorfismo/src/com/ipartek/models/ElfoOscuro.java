package com.ipartek.models;

import javax.swing.*;

public class ElfoOscuro extends Elfo{


    //no tiene atributos

    //contructor

    public ElfoOscuro(int fuerza, String nombre, int intelligencia) {
        super(fuerza, nombre, intelligencia);
    }

    public ElfoOscuro() {
    }


    //getter and setters


    //metodo propio
    public void hacerMagiaNegra(){
        JOptionPane.showMessageDialog(null, "Elfo Ocusro haciendo magia negra");
    }


    // sobreescritura
    @Override
    public void fabricarLembas() {
        JOptionPane.showMessageDialog(null, "Eflo de los bosques fabricando Lembas no muy buenas");
    }

    }
