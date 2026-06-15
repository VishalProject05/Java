public class threaddemo extends Thread {
    public void run() {
        System.out.println("child class");
        Thread.currentThread().setPriority(1);
        System.out.println(Thread.currentThread().getPriority());
    }

    static void main(String[] args) {
        Thread.currentThread().setPriority(10);
        System.out.println(Thread.currentThread().getPriority());

        threaddemo t = new threaddemo();
        t.setPriority(MAX_PRIORITY);
        t.start();
    }
}

