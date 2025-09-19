package com.ipartek.models;

public class Animal {


    private String nombre;

    /// /////////////////////////////
    public Animal (){

    }
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /// //////////////////////////////


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /// //////////////////////////////////


    public void metodoAnimal() {
        System.out.println("Soy un metodo animal");
    }

    public void comer(){
        System.out.println("Comiendo como un animal");
    }

}
