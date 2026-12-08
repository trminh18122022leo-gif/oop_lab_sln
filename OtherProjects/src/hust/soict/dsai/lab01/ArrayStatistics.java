package hust.soict.dsai.lab01;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayStatistics {
    public static void main(String[]args) {
        try(Scanner sc=new Scanner(System.in)) {
            int n=sc.nextInt();
            if(n<=0) {
                System.out.println("Empty array");
                return;
            }
            double[] a=new double[n];
            double sum=0;
            for(int i=0;i<n;i++) {
                a[i]=sc.nextDouble();
                sum+=a[i];
            }
            Arrays.sort(a);
            System.out.println(Arrays.toString(a));
            System.out.println("Sum: "+sum+" Average: "+sum/n);
        }
    }
}
