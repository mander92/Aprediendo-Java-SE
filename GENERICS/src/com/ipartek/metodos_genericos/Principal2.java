package com.ipartek.metodos_genericos;

public class Principal2 {

    public static void main(String[] args) {


      String[] nombres = {"Juanito", "Jorgito", "Jaimito"};
      Integer[] numeros = {1,456,23,167};
      Gato  micifuz = new Gato("Micifuz",4);
      Gato zafiron = new Gato("Zafrón", 8);
      Gato[] gatos = {micifuz,zafiron};

      //Es el progrmamador quien decide el tipo de dato que este recibe
    // en el momento de llamar al metodo
      Utilidades.imprimirArray(nombres);
      Utilidades.imprimirArray(numeros);
      Utilidades.imprimirArray(gatos);
















    }
}
