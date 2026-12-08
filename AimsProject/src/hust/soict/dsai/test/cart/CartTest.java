package hust.soict.dsai.test.cart;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class CartTest {
    public static void main(String[] args) {
        Cart c=new Cart();
        DigitalVideoDisc a=new DigitalVideoDisc("Blue Ocean","Nature",10),b=new DigitalVideoDisc("Space","Science",15);
        c.addDigitalVideoDisc(a,b);
        c.addDigitalVideoDisc(new DigitalVideoDisc[] {
            new DigitalVideoDisc("Moon")
        }
        );
        c.print();
        c.searchById(a.getId());
        c.searchByTitle("ocean moon");
        c.searchByTitle("not found");
        c.removeDigitalVideoDisc(b);
        if(c.getQtyOrdered()!=2||Math.abs(c.totalCost()-10)>0.001)throw new AssertionError();
    }
}
