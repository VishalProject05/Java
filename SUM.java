import java.util.Scanner;

public class SUM{
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = input.nextInt();
        System.out.print("Enter second number : ");
        int b = input.nextInt();
        int c = a + b;
        System.out.println("Sum is " + c);
    }
}