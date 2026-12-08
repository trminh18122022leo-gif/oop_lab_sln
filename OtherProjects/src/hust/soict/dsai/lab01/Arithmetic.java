package hust.soict.dsai.lab01;
import javax.swing.JOptionPane;
public class Arithmetic {
    public static void main(String[] args) {
        try {
            String x=JOptionPane.showInputDialog("First number");
            String y=JOptionPane.showInputDialog("Second number");
            if(x==null||y==null)return;
            double a=Double.parseDouble(x),b=Double.parseDouble(y);
            JOptionPane.showMessageDialog(null,"Sum: "+(a+b)+"\nDifference: "+(a-b)+"\nProduct: "+(a*b)+"\nQuotient: "+(b==0?"Undefined":String.valueOf(a/b)));
        }
        catch(NumberFormatException e) {
            JOptionPane.showMessageDialog(null,"Invalid number");
        }
    }
}
