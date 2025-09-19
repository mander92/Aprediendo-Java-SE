package com.ipartek;

public enum ColorAutomovil {

    //Los enumeradores heredan implicitamente de la clase Enum
    //Por lo tanto no pueden extender de ninguna otra clase
    //otra caracteristica es que tienen clase final por lo que un enumerador no puede ser extendido
    // Estos son objetos
    // En el momento de compilar el programa Java convierte el enumerador en una clase por debajo
    //inmediatamente despues de crear la clase color automovil invoca al constructor para crear las estancias definidas
    //esas instacias las ha decido el programador
    //por tanto un enumerdador se puede definir como una clase con un numero determinado de instacia que son FINAL Y STATIC


    ROJO("Rojo Metalizado", "RO7890"),
    AMARILLO("Amarillo Pollo", "b63654"),
    AZUL("Azul Oceano", "AZ1112"),
    BLANCO("Blanco Alaska", "BL9986"),
    GRIS("Gris Perla", "GR3421");// OBSERVESE QUE ESTE ULTIMO OBJETO ESTA ANOTADO CON ;
    // Si no vamos a defnir mas lineas de codigo detras de la definicion de los objetos no hace falta ;
    //El ; actua como delimitador

    /// /////////////////////////////////////////////////////////////////////

    private String colorComercial;
    private String referenciaDeColor;


    /// //////////////////////////////////////////////////////////////////////

    ColorAutomovil(String colorComercial, String referenciaDeColor) {
        this.colorComercial = colorComercial;
        this.referenciaDeColor = referenciaDeColor;
    }


    /// ////////////////////////////////////////////////////////////////////
    // Los enumeradores no tienen Setters, las instacias son final y static

    public String getColorComercial() {
        return colorComercial;
    }

    public String getReferenciaDeColor() {
        return referenciaDeColor;
    }


    /// //////////////////////////////////////////////////////////////////////////







    /// ////////////////////////////////////////////////////////////////////////////

    // No hace falta sobreescribir el metodo ToString porque ya esta escrito en la clase ENUM de la que hereda

















}
