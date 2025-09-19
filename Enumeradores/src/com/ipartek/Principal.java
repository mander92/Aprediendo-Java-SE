package com.ipartek;

import java.util.ArrayList;
import java.util.List;

public class Principal {


    public static <colores> void main(String[] args) {



    String colorDelCoche = ColorAutomovil.AZUL.getColorComercial();
        System.out.println(ColorAutomovil.AZUL);
        System.out.println(colorDelCoche);

    String resultado = DiasDeLaSemana.LUNES.esFinDeSemana() ? "Es fin de semana" : "No es fin de semana";

        System.out.println("resultado = " + resultado);


        int resultadoOperacion = OperacionMatematica.MULTIPLICAR.aplicar(3,5);

        System.out.println(resultadoOperacion);

        Orco urk = new Orco("Urk");

        urk.metodoOrco1();
        Orco.metodoOrco2();//esto no es buena practica

        List<ColorAutomovil> ColoresdeMisCoches = new ArrayList<>();

        //El forEach es un metodo que tiene todas las colecciones







    }
}
