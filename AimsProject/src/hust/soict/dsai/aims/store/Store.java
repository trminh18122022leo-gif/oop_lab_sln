package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.media.*;
import java.util.*;
public class Store {
    private final ArrayList<Media> itemsInStore=new ArrayList<>();
    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }
    public void addMedia(Media m) {
        if(m!=null&&!itemsInStore.contains(m))itemsInStore.add(m);
        else System.out.println("Cannot add");
    }
    public void removeMedia(Media m) {
        System.out.println(itemsInStore.remove(m)?"Removed":"Not found");
    }
    public Media findTitle(String t) {
        for(Media m:itemsInStore)if(m.getTitle().equalsIgnoreCase(t))return m;
        return null;
    }
    public void print() {
        for(int i=itemsInStore.size()-1;i>=0;i--)System.out.println(itemsInStore.get(i));
    }
}
