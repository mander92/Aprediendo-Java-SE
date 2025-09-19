import javax.swing.*;

public class LLueve {

    public static void main(String[] args) {

        String llueve = JOptionPane.showInputDialog(null, "¿Va a llover? ");

         if(llueve.trim().equalsIgnoreCase("si")){
             JOptionPane.showMessageDialog(null, "llevar paraguas");
         }
         else if (llueve.trim().equalsIgnoreCase("puede")){
            JOptionPane.showMessageDialog(null, "llevar paraguas por si acaso");
         }
         else if (llueve.trim().equalsIgnoreCase("quizas")){
             JOptionPane.showMessageDialog(null, "que te den por culo");
         }
         else{
             JOptionPane.showMessageDialog(null, "no llevar paraguas");
         }

    }
}
