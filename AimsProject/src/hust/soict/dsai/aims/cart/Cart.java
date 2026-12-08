package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class Cart {
    public static final int MAX_NUMBERS_ORDERED=20;
    private DigitalVideoDisc[] itemsOrdered=new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered;
    public int getQtyOrdered() {
        return qtyOrdered;
    }
    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        if(disc==null)return;
        if(qtyOrdered==MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is full");
            return;
        }
        itemsOrdered[qtyOrdered++]=disc;
        System.out.println("The disc has been added");
        if(qtyOrdered==MAX_NUMBERS_ORDERED-1)System.out.println("The cart is almost full");
    }
    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        for(int i=0;i<qtyOrdered;i++)if(itemsOrdered[i]==disc) {
            System.arraycopy(itemsOrdered,i+1,itemsOrdered,i,qtyOrdered-i-1);
            itemsOrdered[--qtyOrdered]=null;
            System.out.println("The disc has been removed");
            return;
        }
        System.out.println("Disc not found");
    }
    public float totalCost() {
        float total=0;
        for(int i=0;i<qtyOrdered;i++)total+=itemsOrdered[i].getCost();
        return total;
    }
    public void addDigitalVideoDisc(DigitalVideoDisc... dvdList) {
        for(DigitalVideoDisc d:dvdList)addDigitalVideoDisc(d);
    }
    public void addDigitalVideoDisc(DigitalVideoDisc a,DigitalVideoDisc b) {
        addDigitalVideoDisc(a);
        addDigitalVideoDisc(b);
    }
    public void print() {
        System.out.println("***********************CART***********************\nOrdered Items:");
        for(int i=0;i<qtyOrdered;i++)System.out.println((i+1)+". "+itemsOrdered[i]);
        System.out.println("Total cost: "+totalCost()+"\n***************************************************");
    }
    public void searchById(int id) {
        for(int i=0;i<qtyOrdered;i++)if(itemsOrdered[i].getId()==id) {
            System.out.println(itemsOrdered[i]);
            return;
        }
        System.out.println("Not found");
    }
    public void searchByTitle(String title) {
        boolean found=false;
        for(int i=0;i<qtyOrdered;i++)if(itemsOrdered[i].isMatch(title)) {
            System.out.println(itemsOrdered[i]);
            found=true;
        }
        if(!found)System.out.println("Not found");
    }
}
