import java.util.Scanner;

public class SumOfDigit {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Sum Of Digit");
        System.out.print("Please enter the number : ");
        int num = input.nextInt();
        int sum = sumofDigits(num);
        System.out.println("Sum of Digits is : "+ sum);
    }
    public static int sumofDigits(int num){
        int sum = 0;
        while(num > 0){
            sum = sum + num%10;
            num = num/10;
        }
        return sum;
    }
}

