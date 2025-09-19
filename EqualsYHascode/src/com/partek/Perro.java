package com.partek;

import java.util.Objects;

public class Perro {


        private String nombre;
        private String colorDeOjos;
        private String getColorDePelo;

        /// //////////////////////////////////////

    public Perro(String nombre, String colorDeOjos, String getColorDePelo) {
            this.nombre = nombre;
            this.colorDeOjos = colorDeOjos;
            this.getColorDePelo = getColorDePelo;
        }

        /// /////////////////////////////////////

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getColorDeOjos() {
            return colorDeOjos;
        }

        public void setColorDeOjos(String colorDeOjos) {
            this.colorDeOjos = colorDeOjos;
        }

        public String getGetColorDePelo() {
            return getColorDePelo;
        }

        public void setGetColorDePelo(String getColorDePelo) {
            this.getColorDePelo = getColorDePelo;
        }

        /// //////////////////////////////////////


        public void ladrar(){
            System.out.println("ladrar");
        }

        public void jugarPelota(){
            System.out.println("Perro jugando a la pelota");
        }



        /// //////////////////////////////////////

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) return false;
        Perro perro = (Perro) o;
        return Objects.equals(nombre, perro.nombre) && Objects.equals(colorDeOjos, perro.colorDeOjos) && Objects.equals(getColorDePelo, perro.getColorDePelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, colorDeOjos, getColorDePelo);
    }
}

