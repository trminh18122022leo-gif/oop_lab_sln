package hust.soict.dsai.aims.media;
public class DigitalVideoDisc extends Disc implements Playable {
    public DigitalVideoDisc(String title) {
        this(title,null,null,0,0);
    }
    public DigitalVideoDisc(String title,String category,float cost) {
        this(title,category,null,0,cost);
    }
    public DigitalVideoDisc(String title,String category,String director,float cost) {
        this(title,category,director,0,cost);
    }
    public DigitalVideoDisc(String title,String category,String director,int length,float cost) {
        super(title,category,director,length,cost);
    }
    public void play() {
        if(getLength()<=0) {
            System.out.println("DVD cannot play");
            return;
        }
        System.out.println("Playing DVD: "+getTitle()+" | DVD length: "+getLength());
    }
    @Override public String toString() {
        return "DVD - "+super.toString()+" - "+getDirector()+" - "+getLength();
    }
}
