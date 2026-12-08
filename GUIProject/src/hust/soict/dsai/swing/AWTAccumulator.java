package hust.soict.dsai.swing;
import java.awt.*;
import java.awt.event.*;
public class AWTAccumulator extends Frame {
    private final TextField input=new TextField(),output=new TextField("0");
    private int sum;
    public AWTAccumulator() {
        super("AWT Accumulator");
        setLayout(new GridLayout(2,2));
        add(new Label("Enter an integer"));
        add(input);
        add(new Label("Accumulated sum"));
        add(output);
        output.setEditable(false);
        input.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    sum+=Integer.parseInt(input.getText().trim());output.setText(String.valueOf(sum));input.setText("");
                }
                catch(NumberFormatException ex) {
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        }
        );
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        }
        );
        setSize(360,120);
        setVisible(true);
    }
    public static void main(String[]args) {
        EventQueue.invokeLater(AWTAccumulator::new);
    }
}
