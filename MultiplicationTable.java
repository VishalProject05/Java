import java.util.Scanner;

public class MultiplicationTable {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Welcome to multiplication World");
        System.out.print("Please enter the number : ");
        int num = in.nextInt();
        multiplicationTable(num);
    }
    public static void multiplicationTable(int num){
        int i = 1;
        while(i <= 10){
            System.out.println(num + " * "+ i +" = " + (num*i));
            i++;
        }
    }
}
