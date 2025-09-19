package com.ipartek.sobreescritura;

import com.ipartek.models.*;

public class Principal2 {
    public static void main(String[] args) {

        //La sobreescritura tambien ocnocida como iverrride consiste en modificar el conportamiento de un metodo heredado sobreescribiendolo

        //Tambien se conoce como polimorfismo de inclusion o polimorfismo de runtime (no llegamos a ver el metodo sobreescrito fisicamente porque la sobreescritura se produce en tiempo de copilacion

        Orco grok = new Orco(6, "grok", 4);
        Elfo irwee = new ElfoDelLosBosques(7, "irwee", 8);
        Humanoide urk = new Orco(6, "urk", 6);
        Elfo gara = new ElfoOscuro();
        irwee.tirarConArco();
        grok.tirarConArco();
        urk.tirarConArco();//aunque sea humanoide sigue tirando fatal porque ya esta sobreescrito o el archivo Orco
        irwee.tirarConArco();
        gara.fabricarLembas();

        String resulrado = irwee.toString();
        System.out.println("resulrado = " + resulrado);//com.ipartek.models.ElfoDelLosBosques@dc24521

        String resultado2 = urk.toString();
        System.out.println("resultado2 = " + resultado2);//com.ipartek.models.Orco@10bdf5e5


    }
}
