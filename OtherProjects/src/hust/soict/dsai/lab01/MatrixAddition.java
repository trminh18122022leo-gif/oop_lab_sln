package hust.soict.dsai.lab01;
import java.util.Scanner;
public class MatrixAddition {
    public static void main(String[]args) {
        try(Scanner s=new Scanner(System.in)) {
            int r=s.nextInt(),c=s.nextInt();
            if(r<=0||c<=0) {
                System.out.println("Invalid size");
                return;
            }
            double[][] a=new double[r][c];
            for(int i=0;i<r;i++)for(int j=0;j<c;j++)a[i][j]=s.nextDouble();
            for(int i=0;i<r;i++)for(int j=0;j<c;j++)a[i][j]+=s.nextDouble();
            for(double[] row:a) {
                for(double x:row)System.out.print(x+" ");
                System.out.println();
            }
        }
    }
}
