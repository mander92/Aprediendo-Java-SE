import javax.swing.*;

public class CalculoAreaRectangulo {

    public static void main(String[] args) {

        //calcular el area de un rectagunlo
        //primero pediremos los datos con un numero tipo float utilizando Jpanel

        //Primero pedimo la base y la convertimos a numero flotante
        String base = JOptionPane.showInputDialog(null, "Escribe la base"+"\n"+"número con dos decimales: ");
        float numeroBase = Float.parseFloat(base);
        JOptionPane.showMessageDialog(null, "has introducido: " + numeroBase);

        //hacemos lo mismo con la altura
        String altura = JOptionPane.showInputDialog(null, "Escribe la altura"+"\n"+"número con dos decimales: ");
        float numeroAltura = Float.parseFloat(altura);
        JOptionPane.showMessageDialog(null, "has introducido: " + numeroAltura);

        calculoRectangulo(numeroBase, numeroAltura);

    }

    static void calculoRectangulo(float numeroBase, float numeroAltura){
        float resultant = numeroAltura * numeroBase;
        JOptionPane.showMessageDialog(null, "El área del rectángulo es: " + "\n" + resultant);
    }

}
