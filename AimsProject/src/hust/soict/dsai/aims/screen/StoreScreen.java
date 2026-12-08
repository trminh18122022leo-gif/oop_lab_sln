package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;
import javax.swing.*;
import java.awt.*;
public class StoreScreen extends JFrame {
    private final Store store;
    private final Cart cart;
    public StoreScreen(Store store,Cart cart) {
        super("AIMS - Store");
        this.store=store;
        this.cart=cart;
        setLayout(new BorderLayout());
        add(createNorth(),BorderLayout.NORTH);
        add(createCenter(),BorderLayout.CENTER);
        setSize(1024,768);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private JPanel createNorth() {
        JPanel p=new JPanel(new BorderLayout());
        p.add(createMenuBar(),BorderLayout.NORTH);
        p.add(createHeader(),BorderLayout.CENTER);
        return p;
    }
    private JMenuBar createMenuBar() {
        JMenuBar b=new JMenuBar();
        JMenu m=new JMenu("Options"),update=new JMenu("Update Store");
        JMenuItem view=new JMenuItem("View store"),vc=new JMenuItem("View cart");
        view.addActionListener(e->refresh());
        vc.addActionListener(e->openCart());
        m.add(view);
        m.add(vc);
        for(String kind:new String[] {
            "Book","CD","DVD"
        }
        ) {
            JMenuItem x=new JMenuItem("Add "+kind);
            x.addActionListener(e-> {
                if(kind.equals("Book"))new AddBookToStoreScreen(store,this);else if(kind.equals("CD"))new AddCompactDiscToStoreScreen(store,this);else new AddDigitalVideoDiscToStoreScreen(store,this);
            }
            );
            update.add(x);
        }
        m.add(update);
        b.add(m);
        return b;
    }
    private JPanel createHeader() {
        JPanel p=new JPanel(new BorderLayout());
        JLabel l=new JLabel("AIMS");
        l.setFont(new Font("SansSerif",Font.BOLD,48));
        l.setForeground(new Color(0,140,160));
        p.add(l,BorderLayout.WEST);
        JButton button=new JButton("View cart");
        button.addActionListener(e->openCart());
        p.add(button,BorderLayout.EAST);
        return p;
    }
    private JScrollPane createCenter() {
        JPanel p=new JPanel(new GridLayout(0,3,8,8));
        for(Media media:store.getItemsInStore())p.add(new MediaStore(media,cart));
        return new JScrollPane(p);
    }
    private void openCart() {
        setEnabled(false);
        CartScreen window=new CartScreen(cart);
        window.addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent event) {
                setEnabled(true);toFront();
            }
        }
        );
    }
    public void refresh() {
        Component old=((BorderLayout)getContentPane().getLayout()).getLayoutComponent(BorderLayout.CENTER);
        if(old!=null)remove(old);
        add(createCenter(),BorderLayout.CENTER);
        revalidate();
        repaint();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> {
            Store s=new Store();Cart c=new Cart();s.addMedia(new Book("Java","IT",10));s.addMedia(new DigitalVideoDisc("Ocean","Nature","An",90,15));CompactDisc cd=new CompactDisc("Music","Pop","Binh","Hoa",12);cd.addTrack(new Track("Sunrise",4));s.addMedia(cd);new StoreScreen(s,c);
        }
        );
    }
}
