import java.util.Scanner;

public class BitwiseXor {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Showcasing Bitwise XOR calculator");
        System.out.print("Enter first number : ");
        int first = input.nextInt();
        System.out.print("Now, enter your second number : ");
        int second = input.nextInt();

        int result = first ^ second;
        System.out.println("Result is "+result);
    }
}
