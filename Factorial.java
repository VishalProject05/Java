import java.util.Scanner;

public class Factorial {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Factorial");
        System.out.print("Please enter the number : ");
        int num = input.nextInt();
        System.out.println("Factorial of " + num + " is " + factorial(num));
    }
    public static long factorial(int num){
        if(num < 2){
            return 1;
        }
        long fact = 1;
        int i =1;
        while(i <= num){
            fact = fact * i;
            i++;
        }
        return fact;
    }
}
