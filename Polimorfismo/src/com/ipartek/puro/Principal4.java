package com.ipartek.puro;

import com.ipartek.models.Caballo;
import com.ipartek.models.ElfoDelLosBosques;
import com.ipartek.models.Wargo;

public class Principal4 {
    public static void main(String[] args) {


        Caballo furia = new Caballo("Furia");
        Wargo dientitos = new Wargo("Dientitos");
        ElfoDelLosBosques elron = new ElfoDelLosBosques(9, "Elron", 9);

        elron.cabalgar(furia);
        elron.cabalgar(dientitos);



    }
}
