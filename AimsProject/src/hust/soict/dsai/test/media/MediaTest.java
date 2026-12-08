package hust.soict.dsai.test.media;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import java.util.*;
public class MediaTest {
    public static void main(String[]args)throws Exception {
        Book b=new Book("Algorithms","IT",12);
        b.addAuthor("An");
        b.addAuthor("An");
        DigitalVideoDisc d=new DigitalVideoDisc("Space","Science","Binh",100,20);
        CompactDisc cd=new CompactDisc("Music","Pop","An","Hoa",10);
        cd.addTrack(new Track("Song",4));
        cd.addTrack(new Track("Song",4));
        if(cd.getLength()!=4)throw new AssertionError("duplicate track");
        List<Media> list=Arrays.asList(b,d,cd);
        for(Media m:list)System.out.println(m);
        Cart cart=new Cart();
        cart.addMedia(b);
        cart.addMedia(d);
        cart.addMedia(cd);
        cart.addMedia(b);
        if(cart.size()!=3||cart.totalCost()!=42f)throw new AssertionError("cart");
        cart.sort(Media.COMPARE_BY_COST_TITLE);
        if(cart.getItemsOrdered().get(0)!=d)throw new AssertionError("sort");
        if(b.equals(null)||b.equals("Algorithms")||!b.equals(new Book("Algorithms","Other",1)))throw new AssertionError("equals");
        cd.play();
        cart.removeMedia(b);
        if(cart.size()!=2)throw new AssertionError();
    }
}
