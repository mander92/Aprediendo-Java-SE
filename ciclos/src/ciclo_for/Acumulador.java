package ciclo_for;

public class Acumulador {

    public static void main(String[] args) {

        int maximo = 5;
        int resultado = 0;

        for (int i = 1; i<= maximo; i++){
            resultado += i;
        }

        System.out.println(resultado);

    }
}
