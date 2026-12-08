package hust.soict.dsai.aims.media;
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
    public void play() {
        if(getLength()<=0) {
            System.out.println("CD cannot play");
            return;
        }
        for(Track t:tracks)if(t.getLength()<=0) {
            System.out.println("CD contains invalid track");
            return;
        }
        System.out.println("Playing CD: "+getTitle()+" | CD length: "+getLength());
        for(Track t:tracks)t.play();
    }
    @Override public String toString() {
        return "CD - "+super.toString()+" - "+artist+" - "+getDirector()+" - "+getLength()+" - "+tracks;
    }
}
