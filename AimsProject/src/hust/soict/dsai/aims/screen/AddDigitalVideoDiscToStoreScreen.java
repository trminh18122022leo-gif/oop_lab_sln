package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    public AddDigitalVideoDiscToStoreScreen(Store store,StoreScreen parent) {
        super(store,parent,"Add DVD","Director","Length");
    }
    protected Media createMedia() {
        return new DigitalVideoDisc(value("Title"),value("Category"),value("Director"),Integer.parseInt(value("Length")),cost());
    }
}
