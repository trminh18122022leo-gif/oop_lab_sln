package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import javafx.fxml.FXML;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javax.swing.*;
public class CartScreenController {
    private final Cart cart;
    private final JFrame frame;
    private FilteredList<Media> filtered;
    private final ListChangeListener<Media> totalListener=c->updateTotal();
    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media,String> colMediaTitle,colMediacategory;
    @FXML private TableColumn<Media,Float> colMediaCost;
    @FXML private Button btnPlay,btnRemove;
    @FXML private Label lblTotal;
    @FXML private TextField tfFilter;
    @FXML private RadioButton radioBtnFilterId,radioBtnFilterTitle;
    public CartScreenController(Cart cart,JFrame frame) {
        this.cart=cart;
        this.frame=frame;
    }
    @FXML private void initialize() {
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colMediacategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<>("cost"));
        filtered=new FilteredList<>(cart.getItemsOrdered(),m->true);
        tblMedia.setItems(filtered);
        tblMedia.getSelectionModel().selectedItemProperty().addListener((o,old,m)->updateButtons(m));
        tfFilter.textProperty().addListener((o,old,v)->showFilteredMedia());
        radioBtnFilterId.selectedProperty().addListener((o,old,v)->showFilteredMedia());
        radioBtnFilterTitle.selectedProperty().addListener((o,old,v)->showFilteredMedia());
        cart.getItemsOrdered().addListener(totalListener);
        updateTotal();
        updateButtons(null);
    }
    public void dispose() {
        cart.getItemsOrdered().removeListener(totalListener);
        tblMedia.setItems(null);
        filtered=null;
    }
    private void updateTotal() {
        lblTotal.setText(String.format("%.2f $",cart.totalCost()));
    }
    private void updateButtons(Media m) {
        btnRemove.setDisable(m==null);
        btnPlay.setDisable(!(m instanceof Playable));
    }
    private void showFilteredMedia() {
        String q=tfFilter.getText().trim();
        filtered.setPredicate(m->q.isEmpty()||(radioBtnFilterId.isSelected()?String.valueOf(m.getId()).equals(q):m.isMatch(q)));
    }
    @FXML private void remove() {
        Media m=tblMedia.getSelectionModel().getSelectedItem();
        if(m!=null)cart.removeMedia(m);
    }
    @FXML private void play() {
        Media m=tblMedia.getSelectionModel().getSelectedItem();
        if(m instanceof Playable)try {
            ((Playable)m).play();
            alert("Playing "+m.getTitle());
        }
        catch(PlayerException e) {
            alert(e.getMessage());
        }
    }
    @FXML private void placeOrder() {
        if(cart.size()==0) {
            alert("Cart is empty");
            return;
        }
        cart.clear();
        alert("Order created");
    }
    @FXML private void back() {
        SwingUtilities.invokeLater(frame::dispose);
    }
    private void alert(String text) {
        Alert a=new Alert(Alert.AlertType.INFORMATION,text);
        a.showAndWait();
    }
}
