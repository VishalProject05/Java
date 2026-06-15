import java.util.Scanner;

public class ArithmeticOperators {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to my calculator....");
        System.out.print("Enter first number : ");
        float a = input.nextInt();
        System.out.print("Enter second number : ");
        float b = input.nextInt();
        System.out.println("Addition of given number is : "+(a+b));
        System.out.println("Subtraction of given number is : "+(a-b));
        System.out.println("Multiplication of given number is : "+(a*b));
        System.out.println("Division of given number is : "+(a/b));
        System.out.println("Modulus of given number is : "+(a%b));
    }
}
