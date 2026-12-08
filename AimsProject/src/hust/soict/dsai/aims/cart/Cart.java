package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.media.*;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
public class Cart {
    public static final int MAX_NUMBERS_ORDERED=20;
    private final ObservableList<Media> itemsOrdered=FXCollections.observableArrayList();
    private final ObservableList<Media> view=FXCollections.unmodifiableObservableList(itemsOrdered);
    public ObservableList<Media> getItemsOrdered() {
        return view;
    }
    public int size() {
        return itemsOrdered.size();
    }
    public void addMedia(Media m) {
        if(m==null||itemsOrdered.contains(m)||size()>=MAX_NUMBERS_ORDERED) {
            System.out.println("Cannot add media");
            return;
        }
        itemsOrdered.add(m);
        System.out.println("Added");
    }
    public void removeMedia(Media m) {
        System.out.println(itemsOrdered.remove(m)?"Removed":"Not found");
    }
    public float totalCost() {
        float s=0;
        for(Media m:itemsOrdered)s+=m.getCost();
        return s;
    }
    public void clear() {
        itemsOrdered.clear();
    }
    public void print() {
        System.out.println("CART");
        for(Media m:itemsOrdered)System.out.println(m);
        System.out.println("Total: "+totalCost());
    }
    public void sort(Comparator<Media> c) {
        Collections.sort(itemsOrdered,c);
    }
    public Media findTitle(String t) {
        for(Media m:itemsOrdered)if(m.getTitle().equalsIgnoreCase(t))return m;
        return null;
    }
    public void searchById(int id) {
        boolean f=false;
        for(Media m:itemsOrdered)if(m.getId()==id) {
            System.out.println(m);
            f=true;
        }
        if(!f)System.out.println("Not found");
    }
    public void searchByTitle(String title) {
        boolean f=false;
        for(Media m:itemsOrdered)if(m.isMatch(title)) {
            System.out.println(m);
            f=true;
        }
        if(!f)System.out.println("Not found");
    }
}
