package hust.soict.dsai.lab01;
import java.util.Scanner;
import java.util.Locale;
public class DaysInMonth {
    static int month(String s) {
        String[] names= {
            "January","February","March","April","May","June","July","August","September","October","November","December"
        }
        ;
        String[] abbr= {
            "Jan.","Feb.","Mar.","Apr.","May","June","July","Aug.","Sept.","Oct.","Nov.","Dec."
        }
        ;
        for(int i=0;i<12;i++)if(s.equalsIgnoreCase(names[i])||s.equalsIgnoreCase(names[i].substring(0,3))||s.equalsIgnoreCase(abbr[i])||s.equals(String.valueOf(i+1)))return i+1;
        return -1;
    }
    static boolean leap(long y) {
        return y%400==0||y%4==0&&y%100!=0;
    }
    public static void main(String[]args) {
        try(Scanner sc=new Scanner(System.in)) {
            int m;
            long y;
            while(true) {
                System.out.println("Month:");
                m=month(sc.nextLine().trim());
                if(m>0)break;
                System.out.println("Invalid month");
            }
            while(true) {
                System.out.println("Full non-negative year:");
                String t=sc.nextLine().trim();
                try {
                    if(!t.matches("[0-9]+"))throw new NumberFormatException();
                    y=Long.parseLong(t);
                    break;
                }
                catch(NumberFormatException ex) {
                    System.out.println("Invalid year");
                }
            }
            int[] days= {
                31,leap(y)?29:28,31,30,31,30,31,31,30,31,30,31
            }
            ;
            System.out.println(days[m-1]);
        }
    }
}
