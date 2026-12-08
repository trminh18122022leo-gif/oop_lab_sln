package hust.soict.dsai.swing;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class NumberGrid extends JFrame {
    private final JButton[] btnNumbers=new JButton[10];
    private final JButton btnDelete=new JButton("DEL"),btnReset=new JButton("C");
    private final JTextField tfDisplay=new JTextField();
    public NumberGrid() {
        super("Number Grid");
        setLayout(new BorderLayout());
        tfDisplay.setEditable(false);
        add(tfDisplay,BorderLayout.NORTH);
        JPanel p=new JPanel(new GridLayout(4,3,4,4));
        addButtons(p);
        add(p,BorderLayout.CENTER);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(320,360);
        setVisible(true);
    }
    private void addButtons(JPanel p) {
        ButtonListener l=new ButtonListener();
        for(int i=0;i<10;i++) {
            btnNumbers[i]=new JButton(String.valueOf(i));
            btnNumbers[i].addActionListener(l);
            p.add(btnNumbers[i]);
        }
        btnDelete.addActionListener(l);
        btnReset.addActionListener(l);
        p.add(btnDelete);
        p.add(btnReset);
    }
    private class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String text=tfDisplay.getText();
            if(e.getSource()==btnDelete) {
                if(!text.isEmpty())tfDisplay.setText(text.substring(0,text.length()-1));
            }
            else if(e.getSource()==btnReset)tfDisplay.setText("");
            else tfDisplay.setText(text+((JButton)e.getSource()).getText());
        }
    }
    public static void main(String[]args) {
        SwingUtilities.invokeLater(NumberGrid::new);
    }
}
