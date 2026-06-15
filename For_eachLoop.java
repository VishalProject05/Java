import java.util.Arrays;
import java.util.Scanner;

public class For_eachLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] arr ={76,54,56,23,12,45,57,78,33};

        for(int num : arr){
            System.out.println(num);
        }
        System.out.println(".........................");
        System.out.println("array element : "+ Arrays.toString(arr));
        int a = input.nextInt();
    }
}
