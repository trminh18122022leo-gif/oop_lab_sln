package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    public AddCompactDiscToStoreScreen(Store store,StoreScreen parent) {
        super(store,parent,"Add CD","Director","Artist","Track title","Track length");
    }
    protected Media createMedia() {
        CompactDisc cd=new CompactDisc(value("Title"),value("Category"),value("Director"),value("Artist"),cost());
        if(!value("Track title").isEmpty())cd.addTrack(new Track(value("Track title"),Integer.parseInt(value("Track length"))));
        return cd;
    }
}
