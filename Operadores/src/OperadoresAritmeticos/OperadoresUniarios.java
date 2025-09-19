package OperadoresAritmeticos;

public class OperadoresUniarios {

    public static void main(String[] args) {


        //Operadores Unarios
        int a = 3, b = -2, resultado = 0;

        var c = true;

        //Operador Unario -
        resultado = -a;
        System.out.println("resultado -a: " + resultado);
        resultado = -b;
        System.out.println("reusltado b: " + resultado);

        //Operador de incremento ++
        a = 3;
        //pre-incremento
        resultado = ++a;
        System.out.println("pre-incrmento: " + resultado);
        a = 3;
        resultado = a++;
        System.out.println("post-incrmento: " + resultado);
        System.out.println("post-incrmento2: " + resultado);




    }
}
