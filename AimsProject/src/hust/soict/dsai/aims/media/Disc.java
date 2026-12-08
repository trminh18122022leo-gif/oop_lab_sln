package hust.soict.dsai.aims.media;
public abstract class Disc extends Media {
    private final int length;
    private final String director;
    protected Disc(String title,String category,String director,int length,float cost) {
        super(title,category,cost);
        this.director=director;
        this.length=length;
    }
    public int getLength() {
        return length;
    }
    public String getDirector() {
        return director;
    }
}
