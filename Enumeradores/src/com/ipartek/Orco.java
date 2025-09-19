package com.ipartek;

public class Orco {


    private String nombre;
    private static Integer nOrcos;
/// //////////////////////////////////////////////
    public Orco(String nombre) {
        this.nombre = nombre;
    }
/// ///////////////////////////////////////////////
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static Integer getnOrcos() {
        return nOrcos;
    }

    public static void setnOrcos(Integer nOrcos) {
        Orco.nOrcos = nOrcos;
    }
/// /////////////////////////////////////////////////////
    public void metodoOrco1(){
        System.out.println("Hola soy un Orco y me llamo" + nombre);
    }

    public static void metodoOrco2(){
        System.out.println("Soy un Orco y me llamo  y somos " + nOrcos);
    }
/// ///////////////////////////////////////////////////////


}
