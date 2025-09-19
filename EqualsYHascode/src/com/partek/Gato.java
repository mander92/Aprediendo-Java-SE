package com.partek;

public class Gato {


    private String nombre;
    private String colorDeOjos;
    private String getColorDePelo;

    /// //////////////////////////////////////

    public Gato(String nombre, String colorDeOjos, String getColorDePelo) {
        this.nombre = nombre;
        this.colorDeOjos = colorDeOjos;
        this.getColorDePelo = getColorDePelo;
    }

    /// /////////////////////////////////////

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColorDeOjos() {
        return colorDeOjos;
    }

    public void setColorDeOjos(String colorDeOjos) {
        this.colorDeOjos = colorDeOjos;
    }

    public String getGetColorDePelo() {
        return getColorDePelo;
    }

    public void setGetColorDePelo(String getColorDePelo) {
        this.getColorDePelo = getColorDePelo;
    }

    /// //////////////////////////////////////


    public void maullar(){
        System.out.println("maullar");
    }

    public void jugarPelota(){
        System.out.println("Gato jugando a la pelota");
    }



    /// //////////////////////////////////////











}
