package hust.soict.dsai.swing;
import javax.swing.*;
import java.awt.*;
public class SwingAccumulator extends JFrame {
    private final JTextField input=new JTextField(),output=new JTextField("0");
    private int sum;
    public SwingAccumulator() {
        super("Swing Accumulator");
        Container c=getContentPane();
        c.setLayout(new GridLayout(2,2));
        c.add(new JLabel("Enter an integer"));
        c.add(input);
        c.add(new JLabel("Accumulated sum"));
        c.add(output);
        output.setEditable(false);
        input.addActionListener(e-> {
            try {
                sum+=Integer.parseInt(input.getText().trim());output.setText(String.valueOf(sum));input.setText("");
            }
            catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,"Enter an integer");
            }
        }
        );
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360,120);
        setVisible(true);
    }
    public static void main(String[]args) {
        SwingUtilities.invokeLater(SwingAccumulator::new);
    }
}
