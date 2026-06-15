import java.util.Scanner;

public class Prime {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to prime Number Checker");
        System.out.print("Please enter the number : ");
        int num = input.nextInt();
        boolean isPrime = isPrime(num);
        if(isPrime){
            System.out.println("Your Number is Prime Number");
        }else{
            System.out.println("Your Number is not Prime Number");
        }

    }
    public static boolean isPrime(int num) {
        int i = 2;
        while(i < num){
            if(num % i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
}