import java.util.Scanner;

public class RelationalOperator {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to driving license portal.");
        System.out.print("Please enter your age : ");
        int age = input.nextInt();
        if(age>=18){
            System.out.println("You are eligible for drive");
        }
        else{
            System.out.println("Beta cycle chalao");
        }
    }
}
