package hust.soict.dsai.aims.media;
import java.util.Comparator;
public class MediaComparatorByTitleCost implements Comparator<Media> {
    public int compare(Media a,Media b) {
        int c=a.getTitle().compareTo(b.getTitle());
        return c!=0?c:Float.compare(b.getCost(),a.getCost());
    }
}
