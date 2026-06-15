import java.util.Scanner;

public class PerimeterOfRectangle {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("This is a program of perimeter of rectangle....");
        System.out.print("Enter first side of rectangle : ");
        int a = input.nextInt();
        System.out.print("Enter second side of rectangle : ");
        int b = input.nextInt();
        System.out.print("Enter third side of rectangle : ");
        int c = input.nextInt();
        System.out.print("Enter fourth side of rectangle : ");
        int d = input.nextInt();

        System.out.print("Perimeter of rectangle is : " +(a+b+c+d));
    }
}
