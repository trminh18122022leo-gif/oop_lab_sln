package hust.soict.dsai.aims.disc;
public class DigitalVideoDisc {
    private static int nbDigitalVideoDiscs;
    private final int id;
    private String title,category,director;
    private int length;
    private float cost;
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
        this.id=++nbDigitalVideoDiscs;
        this.title=title;
        this.category=category;
        this.director=director;
        this.length=length;
        this.cost=cost;
    }
    public int getId() {
        return id;
    }
    public static int getNbDigitalVideoDiscs() {
        return nbDigitalVideoDiscs;
    }
    public void setTitle(String title) {
        this.title=title;
    }
    public boolean isMatch(String query) {
        if(query==null||query.trim().isEmpty()||title==null)return false;
        for(String word:query.trim().toLowerCase(java.util.Locale.ROOT).split("\\s+"))if(title.toLowerCase(java.util.Locale.ROOT).contains(word))return true;
        return false;
    }
    @Override public String toString() {
        return String.format("DVD - %s - %s - %s - %d: %.2f $",title,category,director,length,cost);
    }
    public String getTitle() {
        return title;
    }
    public String getCategory() {
        return category;
    }
    public String getDirector() {
        return director;
    }
    public int getLength() {
        return length;
    }
    public float getCost() {
        return cost;
    }
}
