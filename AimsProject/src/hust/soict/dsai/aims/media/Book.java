package hust.soict.dsai.aims.media;
import java.util.*;
public class Book extends Media {
    private final ArrayList<String> authors=new ArrayList<>();
    private String content="";
    public Book(String title,String category,float cost) {
        super(title,category,cost);
    }
    public void addAuthor(String name) {
        if(name!=null&&!name.trim().isEmpty()&&!authors.contains(name))authors.add(name);
    }
    public void removeAuthor(String name) {
        if(!authors.remove(name))System.out.println("Author not found");
    }
    public void setContent(String content) {
        this.content=content==null?"":content;
    }
    public int getContentLength() {
        return content.trim().isEmpty()?0:content.trim().split("\\s+").length;
    }
    @Override public String toString() {
        return "Book - "+super.toString()+" - authors: "+authors+" - tokens: "+getContentLength();
    }
}
