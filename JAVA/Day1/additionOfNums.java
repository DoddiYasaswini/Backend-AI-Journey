import java.util.Scanner;

public class additionOfNums {
    public static void main(String[] args) {
        int a, b,c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        a = sc.nextInt();
        System.out.print("Enter b value: ");
        b = sc.nextInt();
        System.out.print("Enter c value: ");
        c = sc.nextInt();
        System.out.println("Sum of " + a +", b "+ " and " + b + " is " + (a + b + c));
        sc.close();
    }
}
