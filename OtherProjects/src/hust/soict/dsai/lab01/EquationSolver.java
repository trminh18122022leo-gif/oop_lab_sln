package hust.soict.dsai.lab01;
import java.util.Scanner;
public class EquationSolver {
    static void linear(double a,double b) {
        if(a==0) System.out.println(b==0?"Infinite solutions":"No solution");
        else System.out.println("x = "+(-b/a));
    }
    static void system(double a,double b,double c,double d,double e,double f) {
        // ax+by=e, cx+dy=f
        double D=a*d-b*c,D1=e*d-b*f,D2=a*f-e*c;
        if(D!=0)System.out.println("x1="+D1/D+", x2="+D2/D);
        else if((a==0&&b==0&&e!=0)||(c==0&&d==0&&f!=0)||D1!=0||D2!=0)System.out.println("No solution");
        else System.out.println("Infinite solutions");
    }
    static void quadratic(double a,double b,double c) {
        if(a==0) {
            linear(b,c);
            return;
        }
        double delta=b*b-4*a*c;
        if(delta<0)System.out.println("No real solution");
        else if(delta==0)System.out.println("x = "+(-b/(2*a)));
        else System.out.println("x1="+(-b+Math.sqrt(delta))/(2*a)+", x2="+(-b-Math.sqrt(delta))/(2*a));
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)) {
            System.out.println("1 Linear | 2 System | 3 Quadratic");
            int n=sc.nextInt();
            if(n==1) {
                System.out.println("a b:");
                linear(sc.nextDouble(),sc.nextDouble());
            }
            else if(n==2) {
                System.out.println("a11 a12 a21 a22 b1 b2:");
                system(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
            }
            else if(n==3) {
                System.out.println("a b c:");
                quadratic(sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
            }
            else System.out.println("Invalid choice");
        }
    }
}
