import java.util.Scanner;

public class PrintNumberZeroToN {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Print Number Zero To N");
        System.out.print("Enter a number : ");
        int num = in.nextInt();
        for(int i = 0; i<num; i++){
            System.out.print(i +"\n");
        }
    }
}
