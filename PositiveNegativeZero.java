import java.util.Scanner;

public class PositiveNegativeZero {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        if(num>0){
            System.out.println(num +" is positive");
        }
        else if(num<0){
            System.out.println(num +" is negative");
        }
        else{
            System.out.println("Given number is zero");
        }
    }
}
