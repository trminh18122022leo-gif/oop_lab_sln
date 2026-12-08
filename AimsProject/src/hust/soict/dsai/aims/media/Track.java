package hust.soict.dsai.aims.media;
import hust.soict.dsai.aims.exception.PlayerException;
import java.util.Objects;
public class Track implements Playable {
    private final String title;
    private final int length;
    public Track(String title,int length) {
        this.title=Objects.requireNonNull(title);
        this.length=length;
    }
    public String getTitle() {
        return title;
    }
    public int getLength() {
        return length;
    }
    public void play() throws PlayerException {
        if(length<=0) {
            throw new PlayerException("Track length is non-positive");
        }
        System.out.println("Playing track: "+title+" | Track length: "+length);
    }
    @Override public boolean equals(Object o) {
        return o instanceof Track&&title.equals(((Track)o).title)&&length==((Track)o).length;
    }
    @Override public int hashCode() {
        return Objects.hash(title,length);
    }
    @Override public String toString() {
        return title+" ("+length+")";
    }
}
