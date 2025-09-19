package com.ipartek.entrePrimitivos;

import javax.lang.model.SourceVersion;

public class Principal {


    public static void main(String[] args) {

        /// CASTING AUTOMATICO
        // para que esto suceda hace falta dos premisas

        // 1: Los tipos tienen que ser compatibles (todos los tipos primitivos numericos son compatibles)
        // El tipo char es compatible con todos los tipo numericos primitivos.
        // El tipo boolean no es compatible con ningun tipo primitivo. no se puede castear.
        // 2: Solo puede suceder cuando se hace de un tipo mas pequeño a un tipo mas grande (ver ficha)


        // En estos dos ejemplos se dan las dos premisas

        int i = 100;
        //vamos hacer un casteo automatico de i a float
        float f = i;//casting automatico 100.0

        long l = i;//casteo de i a tipo Long

        // vamos a intentar hacer un casteo automatico de int a char

        //char ch = i;
        //automaticamente no nos deja hacerlo automaticamente.
        // Sin embargo, sí que podemos hacer el casteos manual.

        char ch = (char)i;//Esto es un casteo manual
        //System.out.println("ch = " + ch);// El resultado es 'd'
        //El punto de codigo es U+0064 en base hexadecimal que es igual a 100 en base 10.
        // podemos efectuar cualquier casting no automatico entre cualquier numero primitivo y char

        // los que no podemos hacer es
        int miEntero = 169;
        //boolean miBoolean = miEntero; // No podemos hacer esto porque boolean no es compatible con ninguno
        // boolean miBoolean = (boolean)miEntero; Tampoco se puede manual

        /// //////////////////////////////////////////////////////////////////////////
        // Castin manual
        /// //////////////////////////////////////////////////////////////////////////
        // Si queremos hacer un casting de un tipo mas grande a un tipo mas pequeño (siempore que sean compatibles)
        // debemos hacerlo manualmente
        // Tenemos que ser cuidadosos para que no se produzcan perdidas de datos por rango insuficiente en el nuevo tipo


        //Vamo a ver un caso practico de perdida de datos...
        double miDOuble = 7645832468732248797962387.41649687165487;
        long miLong = (long)miDOuble;
        System.out.println("miLong = " + miLong);
        //NO utilizar el casteo para redondear numeros¡¡¡ para ello java dispone de la clase math

        //vamos a ver un caso en el que el casteo automatico no se produce
        //java mps èrmite hacerlo pero con los resultados desastrosos

        int miint = 199999998;
        short miShort = (short)miint;
        System.out.println("miShort = " + miShort);

        //vamos a intentar utilizar el casting para efectuar un redondeo
        float miFloat = 564536.756F;
        int miInt3 = (int)miFloat;
        System.out.println("miInt3 = " + miInt3); //564536. Esto es un falso positivo
        //NO REDONDEAR NUMEROS ASI. PARA ELLOS JAVA TIENE LA CLASE MATH














    }
}
