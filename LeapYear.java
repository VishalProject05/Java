import java.util.Scanner;

public class LeapYear {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("This is a leap year program.");
        System.out.print("Enter year : ");
        int year = input.nextInt();
        if((year%4==0 && year%100!=0)|| year%400==0){
            System.out.println(year+" is leap year");
        }
        else{
            System.out.println(year +" is not leap year!");
        }
        System.out.println("You successfully execute your program");
    }
}
