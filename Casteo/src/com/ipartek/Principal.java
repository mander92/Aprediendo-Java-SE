package com.ipartek;

public class Principal {



    public static void main(String[] args) {

        /// //////////////////////////////////////////
        //Boxing
        /// //////////////////////////////////////////
        //Autobox

            Integer miWrapperInteger = 67;//Estamos convirtienndo automaticamente un int en un Integer
            int miPrimitivoInteger = 54;
            Integer miIntegro = miPrimitivoInteger;

            Boolean miWrapperBoolean = true;
            boolean miPrimitivoBoolean = false;
            Double miWrapperDouble = 23456.789;

            Long miWrapperLong = 2315546978L;

            //Estamos convirtiendo automaticamente todos estos datos a tipo objeto automaticamente
            //Pero tenemos en cuenta el valor que le pasamos..

            //short miWrapperShort = 2292926295548482;
            Integer miWrapperInteger2 = Integer.valueOf(234);//Esto es lo mismo pero no tiene mucho sentido porque lo podemos hacer con el autoboxing anteriormente hecho

            System.out.println(miWrapperInteger2);

            Double miWrapperDouble2 = Double.valueOf(354.368);

            System.out.println("miWrapperDouble2 = " + miWrapperDouble2);

        /// ///////////////////////////////////////////////////////////
        //UNBOXING
        /// //////////////////////////////////////////////////////////

        int miPrimitivoInt = miWrapperInteger;
        System.out.println(miPrimitivoInt);//miPimitivoInt ya no tiene propiedades y metodos
        boolean miprimitivoBoolean = miWrapperBoolean;//Igual pero con booleanos
        System.out.println(miprimitivoBoolean);




        /// ////////////////////////////////////////////////////////////
        //Los Wappers son objetos inmutables
        /// ////////////////////////////////////////////////////////////



        /// ///////////////////////////////////////////////////////////
        //Comparacion entre wrappers
        /// ///////////////////////////////////////////////////////////


        // Ojo con el integer catching. Al comparar dos numero comprendidos ente -128 y 127 (8 bits)
        // nos puede dar la falsa sensacion que el == funciona correctamente con todos los valores, pero no es así.
        // pero no es así

        Integer miInteger1 = 127;
        Integer miInteger2 = 127;

        String resultadoComparacion = miInteger1 == miInteger2 ? "son iguales" : "son diferentes";
        System.out.println("resultadoComparacion = " + resultadoComparacion);

        // Cuando comparamos dos objetos Wrappers con "==" funciona la logica de los primitivos hasta los 8 bits
        // pero a partir de ahi no
        // para comparar wrapper debemos hacerlo mediante .equals()




    }







}
