package com.ipartek.entreObjetos;

public class Principal {

    public static void main(String[] args) {

    /// CASTEO ENTRE CLASES ///////////////////////

        Animal gumersindaDifrazada = new Vaca("Gumersinda");


    /// /////////////////////////////////
    /// DOWNCAST
    /// /////////////////////////////////

    // Para hacer un downcast tenemos que estar seguros de que gumersindaDisfrazada es una Vaca

    //Si no es asi la presunta operacion que queremos hacer no va a llegar a su fin 
    // ¿Cómo podemos estar seguros??

        String resultado = gumersindaDifrazada instanceof Vaca ? "Es una vaca" : "No es una vaca";
        System.out.println("resultado = " + resultado);

    // En este punto podemos asegurar que el casteo se efectuara correctamente

        Vaca gumersinda = (Vaca)gumersindaDifrazada;
        gumersinda.metodoDeVaca();//vuelvo a recuperar los metodos de vaca

    /// /////////////////////////////////
    /// UPCAST
    /// /////////////////////////////////

        Animal gumersindaDifrazadaDeAnimal = (Animal)gumersinda;

        // Aqui gumersinda ha perdido todos los metodos de vaca

        // Errores de casting

        //String miString = "The Beattles";
        //Integer miInteger = (Integer) miString;//Tipos incompatibles

        //Integer miInteger2 = 34;//autoboxing

        //Long miLong = (Long) miInteger2;//Tipo incompatibles en el arbol de herencia
























    }




};

