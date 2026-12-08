package hust.soict.dsai.test.media;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.exception.PlayerException;
public class PlayerExceptionTest {
    private static void mustFail(Playable media) throws Exception {
        try {
            media.play();
            throw new AssertionError("Expected PlayerException");
        }
        catch (PlayerException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args) throws Exception {
        mustFail(new DigitalVideoDisc("Invalid", "Demo", "Director", 0, 1));
        CompactDisc cd = new CompactDisc("Album", "Music", "Director", "Artist", 1);
        cd.addTrack(new Track("Valid", 5));
        cd.addTrack(new Track("Invalid", 0));
        mustFail(cd);
        new DigitalVideoDisc("Valid", "Demo", "Director", 10, 1).play();
    }
}
