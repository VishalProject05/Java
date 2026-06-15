import java.util.Scanner;

public class CompoundInterest {
    static void main(String[] args) {

        Scanner vishal = new Scanner(System.in);

        System.out.println("This is a program for calculate compound interest....");
        System.out.print("Enter principle amount : ");
        float p = vishal.nextFloat();
        System.out.print("Enter rate : ");
        float r = vishal.nextFloat();
        System.out.print("Enter time : ");
        float t = vishal.nextFloat();

        double Ci = p*Math.pow((1+r/100),t);
        System.out.print("Your compound interest is : "+ Ci);
    }
}
