public class SleepDemo2 extends Thread{
    public void run(){
        for(int i=1; i<=5;i++){
            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println(e);
            }
            System.out.println(i+" : "+Thread.currentThread().getName());
        }
    }

    static void main(String[] args) {
        SleepDemo2 s1 = new SleepDemo2();
        s1.start();
//        s1.run();
        SleepDemo2 s2 = new SleepDemo2();
        s2.start();
//        s2.run();
    }
}
