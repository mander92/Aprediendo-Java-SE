package com.ipartek.sobrecarga;

import com.ipartek.models.Gato;

import javax.swing.*;

public class Pinrcipal3 {


    public static void main(String[] args) {

        Gato gatoCallejero = new Gato();
        System.out.println(gatoCallejero);//aparecera como null los atributos vacios

        Gato silvestre = new Gato("Silvestre", 7, "negro");
        System.out.println("silvestre = " + silvestre);

        Gato micifuz = new Gato("micifuz");
        System.out.println("micifuz = " + micifuz);

        Gato zafiron = new Gato("Zafiron", "Blanco");
        System.out.println("zafiron = " + zafiron);

        String resultado = gatoCallejero.maullandoXVeces(3);
        System.out.println("gato maullando = " + resultado);

        String gatomaullando = gatoCallejero.maullar(7, "miauu¡¡");
        JOptionPane.showMessageDialog(null,gatomaullando);



    }
}
