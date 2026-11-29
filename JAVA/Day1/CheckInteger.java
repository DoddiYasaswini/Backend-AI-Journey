import java.util.Scanner;

public class CheckInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        if (sc.hasNextInt()) {
            System.out.println("The entered value is an integer.");
        } else {
            System.out.println("The entered value is NOT an integer.");
        }
        sc.close();
    }
}
