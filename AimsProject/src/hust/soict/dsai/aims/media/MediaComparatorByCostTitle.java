package hust.soict.dsai.aims.media;
import java.util.Comparator;
public class MediaComparatorByCostTitle implements Comparator<Media> {
    public int compare(Media a,Media b) {
        int c=Float.compare(b.getCost(),a.getCost());
        return c!=0?c:a.getTitle().compareTo(b.getTitle());
    }
}
