package hust.soict.dsai.test.store;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class StoreTest {
    public static void main(String[]args) {
        Store s=new Store();
        DigitalVideoDisc d=new DigitalVideoDisc("Ocean");
        s.addDVD(d);
        if(s.size()!=1)throw new AssertionError();
        s.removeDVD(d);
        if(s.size()!=0)throw new AssertionError();
        s.removeDVD(d);
    }
}
