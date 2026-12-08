package hust.soict.dsai.test.disc;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class TestPassingParameter {
    static void swap(DigitalVideoDisc a,DigitalVideoDisc b) {
        DigitalVideoDisc tmp=a;
        a=b;
        b=tmp;
    }
    static void changeTitle(DigitalVideoDisc d,String title) {
        d.setTitle(title);
    }
    static void swap(DigitalVideoDisc[] a,int i,int j) {
        DigitalVideoDisc tmp=a[i];
        a[i]=a[j];
        a[j]=tmp;
    }
    public static void main(String[]args) {
        DigitalVideoDisc a=new DigitalVideoDisc("Jungle"),b=new DigitalVideoDisc("Cinderella");
        swap(a,b);
        System.out.println(a.getTitle()+" / "+b.getTitle());
        changeTitle(a,b.getTitle());
        System.out.println(a.getTitle());
        DigitalVideoDisc[] pair= {
            a,b
        }
        ;
        swap(pair,0,1);
        if(pair[0]!=b)throw new AssertionError();
    }
}
