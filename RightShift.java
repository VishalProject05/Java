import java.util.Scanner;

public class RightShift {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to showcase of Bitwise RightShift Operator");
        System.out.print("Please enter your number : ");
        int num = input.nextInt();

        int result = num >> 1;
        System.out.println("Result is "+result);
    }
}
