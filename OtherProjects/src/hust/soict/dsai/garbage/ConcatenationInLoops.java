package hust.soict.dsai.garbage;
public class ConcatenationInLoops {
    public static void main(String[]args) {
        int n=10000;
        long t=System.nanoTime();
        String s="";
        for(int i=0;i<n;i++)s+="x";
        System.out.println("String "+(System.nanoTime()-t)+" ns, length "+s.length());
        t=System.nanoTime();
        StringBuffer b=new StringBuffer();
        for(int i=0;i<n;i++)b.append('x');
        System.out.println("Buffer "+(System.nanoTime()-t)+" ns, length "+b.length());
        t=System.nanoTime();
        StringBuilder c=new StringBuilder();
        for(int i=0;i<n;i++)c.append('x');
        System.out.println("Builder "+(System.nanoTime()-t)+" ns, length "+c.length());
    }
}
