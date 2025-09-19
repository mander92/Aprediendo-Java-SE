package com.ipartek.models;

import javax.swing.*;

public class Gato {

    //atributos
    private String nombre;
    private int edad;
    private String color;

    //contructores
    public Gato(){

    }

    public Gato(String nombre) {
        this.nombre = nombre;
    }

    public Gato(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public Gato(String nombre, int edad, String color) {
        this.nombre = nombre;
        this.edad = edad;
        this.color = color;
    }

    //getters y setters


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


    //metodos propios
    public void maullar() {
        JOptionPane.showMessageDialog(null, "gato maullando");

    }
    public void maullar(String maullido) {
        JOptionPane.showMessageDialog(null, "gato maullando: " + maullido);

    }

    public void maullar(int nveces) {
        JOptionPane.showMessageDialog(null, "gato maulló " + nveces + " veces");

    }

    public String maullar(int nveces, String maullido) {
        String maullidoFinal = " ";
        for(int i = 1 ; i <= nveces; i++){
            maullidoFinal += maullido + " ";
        }
        return maullidoFinal.trim();
    }

    public String maullandoXVeces (int numeroMullidos){

        String maullidoFinal = "";


        for(int i = 1 ; i <= numeroMullidos; i++){
            maullidoFinal += " miau¡";
        }

        return maullidoFinal;
    }
        //sobreescritura


    @Override
    public String toString() {
        return "==================================" + "\n"
                + "NOMBRE: " + this.getNombre()+ "\n"
                + "EDAD: " + this.getEdad() + "\n"
                + "COLOR: " + this.getEdad() + "\n"
                + "=================================";
    }




}

