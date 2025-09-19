import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio8 {
    public static void main(String[] args) {
        String opcion;
        List<String> palabrasQueEmpiezanPorA = new ArrayList<>();

        do {
             opcion = JOptionPane.showInputDialog(null, "Escribe 'salir' o 'continuar':");
            opcion =  opcion.trim().toUpperCase();
            if(!opcion.equalsIgnoreCase("salir")){
                if(opcion.startsWith("A")){
                    palabrasQueEmpiezanPorA.add(opcion);
                    JOptionPane.showMessageDialog(null, "Has introducido la palabra " + opcion);
                }else{
                    JOptionPane.showMessageDialog(null, "la palabra no ha sido añadidafor");
                }
            }

        } while (!opcion.equalsIgnoreCase("SALIR"));


        for ( String p : palabrasQueEmpiezanPorA){
            System.out.println(p);
        }
    }
}
