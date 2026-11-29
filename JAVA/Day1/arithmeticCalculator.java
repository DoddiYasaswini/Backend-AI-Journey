import java.util.Scanner;
public class arithmeticCalculator {
    public static void main(String args[]){
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a value: ");
        a=sc.nextInt();
        System.out.print("Enter b value: ");
        b=sc.nextInt();
        System.out.println("Sum of "+a+" and "+b+ " is "+(a+b));
        System.out.println("Difference of "+a+" and "+b+ " is "+(a-b));
        System.out.println("Product of "+a+" and "+b+ " is "+(a*b));
        System.out.println("Quotient of "+a+" and "+b+ " is "+(a/b));
        System.out.println("Remainder of "+a+" and "+b+ " is "+(a%b));
        sc.close();
    }
}
