import java.util.Scanner;

public class Categorize {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter your age : ");
        int age = input.nextInt();
        if(age<=13){
            System.out.println("You are a child");
        }
        else if(age<=20){
            System.out.println("You are a Teenager");
        }
        else if(age<=60){
            System.out.println("You are an Adult");
        }
        else{
            System.out.println("You are a Senior");
        }
    }
}
