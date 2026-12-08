package hust.soict.dsai.aims.store;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class Store {
    private DigitalVideoDisc[] itemsInStore=new DigitalVideoDisc[100];
    private int size;
    public void addDVD(DigitalVideoDisc d) {
        if(d!=null&&size<itemsInStore.length) {
            itemsInStore[size++]=d;
            System.out.println("Added");
        }
        else System.out.println("Cannot add");
    }
    public void removeDVD(DigitalVideoDisc d) {
        for(int i=0;i<size;i++)if(itemsInStore[i]==d) {
            System.arraycopy(itemsInStore,i+1,itemsInStore,i,size-i-1);
            itemsInStore[--size]=null;
            System.out.println("Removed");
            return;
        }
        System.out.println("Not found");
    }
    public int size() {
        return size;
    }
}
