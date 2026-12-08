package hust.soict.dsai.aims.screen;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.store.Store;
public class AddBookToStoreScreen extends AddItemToStoreScreen {
    public AddBookToStoreScreen(Store store,StoreScreen parent) {
        super(store,parent,"Add Book","Author");
    }
    protected Media createMedia() {
        Book b=new Book(value("Title"),value("Category"),cost());
        b.addAuthor(value("Author"));
        return b;
    }
}
