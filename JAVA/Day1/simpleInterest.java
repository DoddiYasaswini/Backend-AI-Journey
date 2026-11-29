import java.util.Scanner;

public class simpleInterest {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount: ");
        double p=sc.nextInt();
        System.out.print("Rate of interest: ");
        int r=sc.nextInt();
        System.out.print("Time: ");
        int t=sc.nextInt();
        System.out.println("Simple intrest: "+ (p*t*r)/100);
        sc.close();
    }
}
