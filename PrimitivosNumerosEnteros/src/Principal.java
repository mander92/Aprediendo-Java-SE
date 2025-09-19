public class Principal {

    public static void main(String[] args) {

        byte miValorByte = -128; // 8 bits. Solo utilizamos 7 bits porque uno es para el signo
        short miValorShort = 32767; //16 bits - 1 para signo
        int miValorEntero = 2147483647; //32 bits - 1 para signo
        long miValorLong = 85686969696L; //64 bits -1 para signo

        // miValorByte // los Primitivos NO TIENEN PROPUEDADES NI METODOS
        // Todos los primitivos tienen *hermanos mayores* llamados wrappoers
        // En la practica su manejo es identico

        Byte miObjectoByte = -128;
        // miObjetoByte. // los objetos TIENEN PROPIEDADES Y METODOS

        System.out.println(miValorByte);


    }

}
