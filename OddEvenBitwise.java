import java.util.Scanner;

public class OddEvenBitwise {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Odd/Even Calculator");
        System.out.print("Please enter your number : ");
        int num = input.nextInt();

        if((num & 1)==1){
            System.out.println(num+" is odd");
        }
        else{
            System.out.println(num+" is even");
        }
    }
}
