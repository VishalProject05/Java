import java.util.Scanner;

public class BitwiseCompliment {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to showcase of Not/Compliment");
        System.out.print("Please enter your number : ");
        int num = input.nextInt();

        int result = ~num;
        System.out.println("Result is "+result);
    }
}
