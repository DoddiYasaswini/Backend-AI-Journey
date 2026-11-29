import java.util.Scanner;
public class kiloToMiles {
    public static void main(String[] args) {
         int kilo;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter no.of kilometers: ");
        kilo=sc.nextInt();
        System.out.println("Miles= "+kilo*0.6213);
        sc.close();
    }
}
