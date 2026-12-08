package hust.soict.dsai.aims.media;
import hust.soict.dsai.aims.exception.PlayerException;
import java.util.*;
public class CompactDisc extends Disc implements Playable {
    private final String artist;
    private final ArrayList<Track> tracks=new ArrayList<>();
    public CompactDisc(String title,String category,String director,String artist,float cost) {
        super(title,category,director,0,cost);
        this.artist=artist;
    }
    public String getArtist() {
        return artist;
    }
    public void addTrack(Track t) {
        if(t!=null&&!tracks.contains(t)) {
            tracks.add(t);
            System.out.println("Track added");
        }
        else System.out.println("Track already present or invalid");
    }
    public void removeTrack(Track t) {
        System.out.println(tracks.remove(t)?"Track removed":"Track not found");
    }
    @Override public int getLength() {
        int length=0;
        for(Track t:tracks)length+=t.getLength();
        return length;
    }
    public void play() throws PlayerException {
        if(getLength()<=0) {
            throw new PlayerException("CD length is non-positive");
        }
        for(Track t:tracks)if(t.getLength()<=0) {
            throw new PlayerException("CD contains invalid track: "+t.getTitle());
        }
        System.out.println("Playing CD: "+getTitle()+" | CD length: "+getLength());
        for(Track t:tracks) {
            try {
                t.play();
            }
            catch(PlayerException e) {
                throw new PlayerException("CD cannot play: "+t.getTitle(),e);
            }
        }
    }
    @Override public String toString() {
        return "CD - "+super.toString()+" - "+artist+" - "+getDirector()+" - "+getLength()+" - "+tracks;
    }
}
