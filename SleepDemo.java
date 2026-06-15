public class SleepDemo {
    static void main(String[] args) throws InterruptedException {
        for(int i=0; i<=15;i++){
            Thread.sleep(2000);
            System.out.println(i);
        }
    }
}
