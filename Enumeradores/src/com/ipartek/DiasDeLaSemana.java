package com.ipartek;

public enum DiasDeLaSemana {


    /// Los objetos de un enumerador porque cada constante pueden tener metodos propios porque cada constante de un enumerador es un objeto unico de esa clase
    ///
    LUNES,
    MARTES,
    MIERCOLES,
    JUEVES,
    VIERNES,
    SABADO,
    DOMINGO;

    /// ///////////////////////////////////////////



    /// //////////////////////////////////////////



    /// ////////////////////////////////////////////

    public boolean esFinDeSemana(){
        return this == SABADO || this == DOMINGO;
    }



    /// ////////////////////////////////////////////
























}
