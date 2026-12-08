package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
import javax.swing.*;
import java.awt.*;
import java.util.*;
public abstract class AddItemToStoreScreen extends JFrame {
    protected final Store store;
    protected final StoreScreen parent;
    protected final Map<String,JTextField> fields=new LinkedHashMap<>();
    private final JPanel form=new JPanel(new GridLayout(0,2,6,6));
    protected AddItemToStoreScreen(Store store,StoreScreen parent,String title,String... extra) {
        super(title);
        this.store=store;
        this.parent=parent;
        setLayout(new BorderLayout());
        JMenuBar bar=new JMenuBar();
        JMenu options=new JMenu("Options");
        JMenuItem view=new JMenuItem("View store");
        view.addActionListener(e-> {
            parent.refresh();parent.toFront();dispose();
        }
        );
        options.add(view);
        bar.add(options);
        setJMenuBar(bar);
        for(String name:new String[] {
            "Title","Category","Cost"
        }
        )field(name);
        for(String name:extra)field(name);
        add(form,BorderLayout.CENTER);
        JButton add=new JButton("Add item");
        add.addActionListener(e-> {
            try {
                Media m=createMedia();int n=store.getItemsInStore().size();store.addMedia(m);if(n==store.getItemsInStore().size())throw new IllegalArgumentException("Duplicate media");parent.refresh();dispose();
            }
            catch(IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage());
            }
        }
        );
        add(add,BorderLayout.SOUTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(parent);
        setVisible(true);
    }
    private void field(String name) {
        JTextField f=new JTextField(18);
        fields.put(name,f);
        form.add(new JLabel(name));
        form.add(f);
    }
    protected String value(String key) {
        return fields.get(key).getText().trim();
    }
    protected float cost() {
        return Float.parseFloat(value("Cost"));
    }
    protected abstract Media createMedia();
}
