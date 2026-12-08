package hust.soict.dsai.aims;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;
import java.util.Scanner;
public class Aims {
    private final Store store=new Store();
    private final Cart cart=new Cart();
    private final Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        new Aims().run();
    }
    String ask(String s) {
        System.out.println(s);
        return sc.nextLine().trim();
    }
    int number(String s) {
        return Integer.parseInt(ask(s));
    }
    void run() {
        store.addMedia(new DigitalVideoDisc("Ocean","Nature","An",90,12));
        store.addMedia(new Book("Java","IT",9));
        CompactDisc cd=new CompactDisc("Morning","Music","Binh","Hoa",20);
        cd.addTrack(new Track("Sunrise",5));
        store.addMedia(cd);
        while(true) {
            try {
                switch(ask("AIMS: 1 View store | 2 Update store | 3 See current cart | 0 Exit")) {
                    case "1":viewStore();
                    break;
                    case "2":updateStore();
                    break;
                    case "3":viewCart();
                    break;
                    case "0":return;
                    default:System.out.println("Invalid option");
                }
            }
            catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    void play(Media m) {
        if(m instanceof Playable) {
            try {
                ((Playable)m).play();
            }
            catch(hust.soict.dsai.aims.exception.PlayerException e) {
                System.err.println(e.getMessage());
                System.err.println(e.toString());
                e.printStackTrace();
            }
        }
        else System.out.println("Not playable");
    }
    Media chooseStore() {
        Media m=store.findTitle(ask("Media title:"));
        if(m==null)System.out.println("Not found");
        return m;
    }
    void viewStore() {
        while(true) {
            store.print();
            String op=ask("1 Details | 2 Add to cart | 3 Play | 4 Cart | 0 Back");
            if(op.equals("0"))return;
            if(op.equals("4")) {
                viewCart();
                continue;
            }
            if(!op.matches("[123]"))continue;
            Media m=chooseStore();
            if(m==null)continue;
            if(op.equals("1")) {
                System.out.println(m);
                String x=ask(m instanceof Playable?"1 Add to cart | 2 Play | 0 Back":"1 Add to cart | 0 Back");
                if(x.equals("1"))cart.addMedia(m);
                else if(x.equals("2"))play(m);
            }
            else if(op.equals("2")) {
                cart.addMedia(m);
                System.out.println("Cart size: "+cart.size());
            }
            else play(m);
        }
    }
    void updateStore() {
        String op=ask("1 Add | 2 Remove | 0 Back");
        if(op.equals("2")) {
            Media m=chooseStore();
            if(m!=null)store.removeMedia(m);
            return;
        }
        if(!op.equals("1"))return;
        String type=ask("1 Book | 2 DVD | 3 CD");
        String title=ask("Title"),cat=ask("Category");
        float cost=Float.parseFloat(ask("Cost"));
        if(type.equals("1")) {
            Book b=new Book(title,cat,cost);
            String author=ask("Author (optional)");
            if(!author.isEmpty())b.addAuthor(author);
            store.addMedia(b);
        }
        else if(type.equals("2"))store.addMedia(new DigitalVideoDisc(title,cat,ask("Director"),number("Length"),cost));
        else if(type.equals("3")) {
            CompactDisc cd=new CompactDisc(title,cat,ask("Director"),ask("Artist"),cost);
            int n=number("Track count");
            for(int i=0;i<n;i++)cd.addTrack(new Track(ask("Track title"),number("Length")));
            store.addMedia(cd);
        }
    }
    void viewCart() {
        while(true) {
            cart.print();
            String op=ask("1 Filter | 2 Sort | 3 Remove | 4 Play | 5 Place order | 0 Back");
            switch(op) {
                case "0":return;
                case "1":if(ask("1 ID | 2 Title").equals("1"))cart.searchById(number("ID"));
                else cart.searchByTitle(ask("Title"));
                break;
                case "2":cart.sort(ask("1 Title | 2 Cost").equals("1")?Media.COMPARE_BY_TITLE_COST:Media.COMPARE_BY_COST_TITLE);
                break;
                case "3": {
                    Media m=cart.findTitle(ask("Title"));
                    if(m!=null)cart.removeMedia(m);
                    else System.out.println("Not found");
                    break;
                }
                case "4":play(cart.findTitle(ask("Title")));
                break;
                case "5":if(cart.size()>0) {
                    System.out.println("Order created");
                    cart.clear();
                }
                else System.out.println("Empty cart");
                break;
                default:System.out.println("Invalid choice");
            }
        }
    }
}
