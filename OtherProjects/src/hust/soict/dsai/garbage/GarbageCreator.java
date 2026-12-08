package hust.soict.dsai.garbage;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
public class GarbageCreator {
    public static void main(String[]args)throws Exception {
        if(args.length!=1) {
            System.out.println("Provide path to a UTF-8 text file");
            return;
        }
        byte[] bytes=Files.readAllBytes(Paths.get(args[0]));
        if(bytes.length>100000)throw new IllegalArgumentException("Use a text file at most 100 KB for this safe demo");
        String input=new String(bytes,StandardCharsets.UTF_8);
        long t=System.nanoTime();
        String result="";
        for(char c:input.toCharArray())result+=c;
        System.out.println("Characters: "+result.length()+" time: "+(System.nanoTime()-t)+" ns");
    }
}
