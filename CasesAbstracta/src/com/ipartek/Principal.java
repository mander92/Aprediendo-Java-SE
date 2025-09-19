package com.ipartek;

public class Principal {


    public static void main(String[] args) {


        ElfoOscuro irwee = new ElfoOscuro("Irwee",9,10);
        ElfoDeLosBosques elron = new ElfoDeLosBosques("Elron",7,9);
        Orco urk = new Orco("Urk",6,4);

        urk.tirarConArco();
        elron.tirarConArco();
        irwee.tirarConArco();

        //ElfoOscuro irweSinDisfraz = (ElfoOscuro) irwee;//downcast

        Caballo trueno = new Caballo(8,"Trueno");
        irwee.cabalgar(trueno);

        trueno.calbal();



















    }











}
