package com.ipartek.POLIMORFISMO;

import java.util.ArrayList;
import java.util.List;

public abstract class Edificio extends LaGranja{


    private String denominacion;
    private Integer capacidadDeOcupantes;
    private List<Empleado> ocupantes = new ArrayList<>();

    /// ///////////////////////////////////////////////


    public Edificio(Double precio, String denominacion, Integer capacidadDeOcupantes) {
        super(precio);
        this.denominacion = denominacion;
        this.capacidadDeOcupantes = capacidadDeOcupantes;
    }


    /// ///////////////////////////////////////////////

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public Integer getCapacidadDeOcupantes() {
        return capacidadDeOcupantes;
    }

    public void setCapacidadDeOcupantes(Integer capacidadDeOcupantes) {
        this.capacidadDeOcupantes = capacidadDeOcupantes;
    }

    public List<Empleado> getOcupantes() {
        return ocupantes;
    }

    public void setOcupantes(List<Empleado> ocupantes) {
        this.ocupantes = ocupantes;
    }

    /// //////////////////////////////////////////////////













}
