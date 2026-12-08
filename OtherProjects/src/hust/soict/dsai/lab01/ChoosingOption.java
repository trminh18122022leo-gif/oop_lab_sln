package hust.soict.dsai.lab01;
import javax.swing.JOptionPane;
public class ChoosingOption {
    public static void main(String[] args) {
        int c=JOptionPane.showConfirmDialog(null,"Change ticket class?","Ticket",JOptionPane.YES_NO_OPTION);
        JOptionPane.showMessageDialog(null,c==JOptionPane.YES_OPTION?"Yes":c==JOptionPane.NO_OPTION?"No":"Cancelled");
    }
}
