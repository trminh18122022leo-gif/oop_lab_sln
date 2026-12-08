package hust.soict.dsai.aims;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class Aims {
    public static void main(String[] args) {
        Cart cart=new Cart();
        DigitalVideoDisc a=new DigitalVideoDisc("Ocean","Nature","An",90,12.5f),b=new DigitalVideoDisc("Space","Science","Binh",100,15f);
        cart.addDigitalVideoDisc(a);
        cart.addDigitalVideoDisc(b);
        System.out.println("Total: "+cart.totalCost());
        cart.removeDigitalVideoDisc(a);
        System.out.println("After removal: "+cart.totalCost());
    }
}
