package com.ipartek;

public class Caballo extends Animal implements Cabalgable{


    private String nombre;
     /// /////////////////////////////


    public Caballo(int edad, String nombre) {
        super(edad);
        this.nombre = nombre;
    }


    //////////////////////////////////

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    /// ///////////////////////////////////

    public void metodoCaballo(){
        System.out.println("Soy un metodo de Caballo");
    }


    @Override
    public void calbal() {
        System.out.println("Cabalgando como loco");
    }
}




