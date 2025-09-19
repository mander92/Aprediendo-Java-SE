package com.ipartek.POLIMORFISMO;

import java.util.ArrayList;
import java.util.List;

public class Casa extends Edificio{

    private Integer numeroDePlazasDeGaraje;
    private List<iAparcable> garaje = new ArrayList<>();

    /// //////////////

    public Casa(Double precio, String denominacion, Integer capacidadDeOcupantes, Integer numeroDePlazasDeGaraje) {
        super(precio, denominacion, capacidadDeOcupantes);
        this.numeroDePlazasDeGaraje = numeroDePlazasDeGaraje;
    }

    /// ////////////////////////////////////

    public Integer getNumeroDePlazasDeGaraje() {
        return numeroDePlazasDeGaraje;
    }

    public void setNumeroDePlazasDeGaraje(Integer numeroDePlazasDeGaraje) {
        this.numeroDePlazasDeGaraje = numeroDePlazasDeGaraje;
    }

    public List<iAparcable> getGaraje() {
        return garaje;
    }

    public void setGaraje(List<iAparcable> garaje) {
        this.garaje = garaje;
    }

    /// /////////////////////////////////////




    /// //////////////////////////////////////






}
