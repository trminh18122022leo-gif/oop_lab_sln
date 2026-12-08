package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.cart.Cart;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javax.swing.*;
public class CartScreen extends JFrame {
    public CartScreen(Cart cart) {
        super("AIMS - Cart");
        JFXPanel panel=new JFXPanel();
        add(panel);
        setSize(1024,768);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        Platform.runLater(()-> {
            try {
                Platform.setImplicitExit(false);FXMLLoader loader=new FXMLLoader(getClass().getResource("cart.fxml"));CartScreenController controller=new CartScreenController(cart,this);loader.setController(controller);panel.setScene(new Scene(loader.load()));SwingUtilities.invokeLater(()->addWindowListener(new java.awt.event.WindowAdapter() {
                    public void windowClosed(java.awt.event.WindowEvent event) {
                        Platform.runLater(()-> {
                            controller.dispose();panel.setScene(null);
                        }
                        );
                    }
                }
                ));
            }
            catch(Exception ex) {
                SwingUtilities.invokeLater(()->JOptionPane.showMessageDialog(this,ex.toString()));
            }
        }
        );
    }
}
