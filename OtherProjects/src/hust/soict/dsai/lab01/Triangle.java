package hust.soict.dsai.lab01;
import java.util.Scanner;
public class Triangle {
    public static void main(String[] args) {
        try(Scanner s=new Scanner(System.in)) {
            System.out.println("Height:");
            int n=s.nextInt();
            if(n<=0) {
                System.out.println("Invalid height");
                return;
            }
            for(int i=1;i<=n;i++) {
                for(int j=0;j<n-i;j++)System.out.print(" ");
                for(int j=0;j<2*i-1;j++)System.out.print("*");
                System.out.println();
            }
        }
    }
}
