package com.ipartek.clases_genericas;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Principal1 {

    public static void main(String[] args) {


        Caja laCaja = new Caja("hola");

        //Es aqui donde el programador decide que es T
        CajaG<String> laCajaG = new CajaG<>("La caja");

        System.out.println(laCajaG);
        //System.out.println(laCaja);

        Vaca laVaca1 = new Vaca("manolita");

        CajaG<Vaca> laVaca = new CajaG<>(laVaca1);
        System.out.println(laVaca);



    }
}
