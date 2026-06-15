import java.util.Scanner;

public class EvenOdd {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        if(num%2==0 && num!=0){
            System.out.println(num+" is even");
        }
        else if(num==0){
            System.out.println(num +" is neither even or odd");
        }
        else{
            System.out.println(num +" is odd");
        }
    }
}
