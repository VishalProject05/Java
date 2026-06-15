import java.util.Scanner;

public class AreaOfTriangle {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("This is a program....");
        System.out.print("Enter breadth of triangle : ");
        float b = input.nextFloat();
        System.out.print("Enter height of triangle : ");
        float h = input.nextFloat();

        float area= 0.5F*b*h;
        System.out.print("Area of triangle : " +area);
    }
}
