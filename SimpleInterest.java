import java.util.Scanner;

public class SimpleInterest {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("This is a simple interest program...");
        System.out.print("Enter principle amount : ");
        int p = input.nextInt();
        System.out.print("Enter Rate : ");
        int r = input.nextInt();
        System.out.print("Enter Time : ");
        int t = input.nextInt();

        int si = (p*r*t)/100;
        System.out.print("Simple Interest = "+ si);
    }
}
