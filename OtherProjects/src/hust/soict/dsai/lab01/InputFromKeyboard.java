package hust.soict.dsai.lab01;
import java.util.Scanner;
public class InputFromKeyboard {
    public static void main(String[] args) {
        try(Scanner s=new Scanner(System.in)) {
            System.out.println("Name:");
            String name=s.nextLine();
            System.out.println("Age:");
            int age=s.nextInt();
            System.out.println("Height in metres:");
            double height=s.nextDouble();
            System.out.println(name+", "+age+" years old, "+height+" m");
        }
    }
}
