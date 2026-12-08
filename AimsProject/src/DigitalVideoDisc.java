public class DigitalVideoDisc {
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
        this.title=title;
        this.category=category;
        this.director=director;
        this.length=length;
        this.cost=cost;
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
