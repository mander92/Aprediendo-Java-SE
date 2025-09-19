package com.ipartek.HERENCIA;

public abstract class Animal implements IDos, IUna {


    public void metodoAnimal(){
        System.out.println("Soy un metodo Animal");
    }


    @Override
    public void metodoIUna1() {

    }

    @Override
    public void metodoIUna2() {

    }
}
