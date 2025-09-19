package com.ipartek.entreObjetos;

public class Vaca extends Animal{

    private String nombre;
    /// ////////////////////////////////
    public Vaca(String nombre) {
        this.nombre = nombre;
    }
    /// ///////////////////////////////
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    /// ///////////////////////////
    public void metodoDeVaca(){
        System.out.println("metodo de vaca");
    }

    /// /////////////////////////
    @Override
    public String toString() {
        return "Vaca{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
