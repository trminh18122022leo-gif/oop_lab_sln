package hust.soict.dsai.aims.media;
import java.util.*;
public abstract class Media {
    private static int counter;
    private final int id;
    private final String title,category;
    private final float cost;
    protected Media(String title,String category,float cost) {
        if(title==null||title.trim().isEmpty()||!Float.isFinite(cost)||cost<0)throw new IllegalArgumentException("Invalid title or price");
        this.id=++counter;
        this.title=title;
        this.category=category;
        this.cost=cost;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getCategory() {
        return category;
    }
    public float getCost() {
        return cost;
    }
    public boolean isMatch(String query) {
        if(query==null||query.trim().isEmpty())return false;
        for(String word:query.trim().toLowerCase(Locale.ROOT).split("\\s+"))if(title.toLowerCase(Locale.ROOT).contains(word))return true;
        return false;
    }
    @Override public boolean equals(Object o) {
        return o instanceof Media&&title.equals(((Media)o).title);
    }
    @Override public int hashCode() {
        return title.hashCode();
    }
    public static final Comparator<Media> COMPARE_BY_TITLE_COST=new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE=new MediaComparatorByCostTitle();
    @Override public String toString() {
        return id+" - "+title+" - "+category+" - "+cost+" $";
    }
}
