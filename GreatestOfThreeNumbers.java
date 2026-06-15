import java.util.Scanner;

public class GreatestOfThreeNumbers {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("GREATEST OF THREE NUMBERS");
        System.out.print("Enter first number : ");
        int num1 = input.nextInt();
        System.out.print("Enter second number : ");
        int num2 = input.nextInt();
        System.out.print("Enter three number : ");
        int num3 = input.nextInt();
        if(num1>num2){
            System.out.println(num1 +" is greatest");
        }
        else{
            if(num2>num3){
                System.out.println(num2 +" is greatest");
            }
            else{
                if(num1==num2 && num2==num3){
                    System.out.println("All are same");
                }
                else{
                    System.out.println(num3 +" is greatest");
                }
            }
        }
    }
}
