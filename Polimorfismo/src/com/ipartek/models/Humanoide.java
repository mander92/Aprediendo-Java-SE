package com.ipartek.models;

import javax.swing.*;

public class Humanoide {

    private String nombre;
    private int fuerza;//parametrizado del 0-10
    private int intelligencia; //parametrizada del 0-10


    /// //////////////////////////////


    public Humanoide(){

    }

    public Humanoide(int fuerza, String nombre, int intelligencia) {
        this.fuerza = fuerza;
        this.nombre = nombre;
        this.intelligencia = intelligencia;
    }

    /// ////////////////////////////////////

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIntelligencia() {
        return intelligencia;
    }

    public void setIntelligencia(int intelligencia) {
        this.intelligencia = intelligencia;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }


    /// /////////////////////////////////////////
    public void cabalgar(Animal elAnimal){
        System.out.println(this.getNombre() + " cabalgando a " + elAnimal.getNombre());
    }

    public void tirarConArco(){
        JOptionPane.showMessageDialog(null,"Humanoide tirando con arco");
    }

}
