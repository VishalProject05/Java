import java.util.Scanner;

public class FahrenheitToCelsius {
    static void main(String[] args) {
        System.out.println("//*Fahrenheit to Celsius  Converter*//");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Fahrenheit  temperature : ");
        float f = input.nextFloat();

        float c = (f-32)*5.0f/9.0f;

        System.out.print("Temperature in Celsius is "+c);
    }
}
