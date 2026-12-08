package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import javax.swing.*;
import java.awt.*;
public class MediaStore extends JPanel {
    private final Media media;
    public MediaStore(Media media,Cart cart) {
        this.media=media;
        setLayout(new BorderLayout(4,4));
        setBorder(BorderFactory.createEtchedBorder());
        add(new JLabel(media.getTitle(),SwingConstants.CENTER),BorderLayout.NORTH);
        add(new JLabel(String.format("%.2f $",media.getCost()),SwingConstants.CENTER),BorderLayout.CENTER);
        JPanel actions=new JPanel();
        JButton add=new JButton("Add to cart");
        add.addActionListener(e-> {
            int n=cart.size();cart.addMedia(media);JOptionPane.showMessageDialog(this,cart.size()>n?"Added to cart":"Cannot add (duplicate or full cart)");
        }
        );
        actions.add(add);
        if(media instanceof Playable) {
            JButton play=new JButton("Play");
            play.addActionListener(e-> {
                try {
                    ((Playable)media).play();JOptionPane.showMessageDialog(this,"Playing: "+media);
                }
                catch(PlayerException ex) {
                    JOptionPane.showMessageDialog(this,ex.getMessage(),"Player error",JOptionPane.ERROR_MESSAGE);
                }
            }
            );
            actions.add(play);
        }
        add(actions,BorderLayout.SOUTH);
    }
}
