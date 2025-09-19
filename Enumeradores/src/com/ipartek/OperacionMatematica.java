package com.ipartek;

public enum OperacionMatematica {























    //¿Cómo hacemos una sobreescritura de un método abstarcto en un enumerador??

    SUMAR{
        @Override
        public int aplicar(int a, int b) {
            return a+b;
        }
    },
    RESTAR{
        @Override
        public int aplicar(int a, int b) {
            return a+b;
        }
    },
    MULTIPLICAR{
        @Override
        public int aplicar(int a, int b) {
            return a * b;
        }
    };

    /// ///////////


    /// /////////


    /// //////////

    // Un enumerador pueden tener metodos abstracto. Pero como es final no pueden ser extendida.
    // La consecuencia seria que nunca va a tener una cibclase que sobreescriba el metodo.
    //
    public abstract int aplicar(int a, int b);


    /// /////////
}
