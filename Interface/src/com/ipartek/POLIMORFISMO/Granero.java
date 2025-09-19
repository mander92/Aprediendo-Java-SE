package com.ipartek.POLIMORFISMO;

import java.util.ArrayList;
import java.util.List;

public class Granero extends Edificio{

    private Integer capacidadDeProductos;
    private List<iAlmacenable> productos = new ArrayList<>();



    /// //////////////////////////////


    public Granero(Double precio, String denominacion, Integer capacidadDeOcupantes, Integer capacidadDeProductos) {
        super(precio, denominacion, capacidadDeOcupantes);
        this.capacidadDeProductos = capacidadDeProductos;
    }

    /// ////////////////////////////////

    public List<iAlmacenable> getProductos() {
        return productos;
    }

    public void setProductos(List<iAlmacenable> productos) {
        this.productos = productos;
    }

    public Integer getCapacidadDeProductos() {
        return capacidadDeProductos;
    }

    public void setCapacidadDeProductos(Integer capacidadDeProductos) {
        this.capacidadDeProductos = capacidadDeProductos;
    }


    /// ////////////////////////////////










    /// ///////////////////////////////////


















}
