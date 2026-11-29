import java.util.Scanner;
public class areaCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius: ");
        int r=sc.nextInt();
        System.out.println("Area of a circle: "+(3.14*r*r));
        System.out.println("Perimeter of a circle: "+(3.14*2*r));
        System.out.print("Enter length: ");
        int l=sc.nextInt();
        System.out.print("Enter breadth: ");
        int b=sc.nextInt();
        System.out.println("Area of a rectangle: "+(l*b));
        System.out.println("Perimeter of a rectangle: "+2*(l+b));
        System.out.print("Enter side: ");
        int s=sc.nextInt();
        System.out.println("Area of a square: "+(s*s));
        System.out.println("Perimeter of a square: "+(4*s));
        sc.close();
    }
}
