import java.util.Scanner;

public class GradesOfStudent {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Grades Of Students");
        System.out.print("Enter your marks : ");
        int marks = input.nextInt();
        if(marks>100){
            System.out.println("please enter your marks between 0-100");
        }
        else if(marks>90){
            System.out.println("Grade A");
        }
        else if(marks>75){
            System.out.println("Grade B");
        }
        else if(marks>60){
            System.out.println("Grade C");
        }
        else if(marks>30){
            System.out.println("Grade D");
        }
        else{
            System.out.println("Grade F");
        }
    }
}
