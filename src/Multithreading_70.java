public class Multithreading_70 {
    public static void main(String[] args) {

        // multithreading = enables a program to run multiple threads concurrently
        // (thread = a set of instructions that run independently)
        // useful for background tasks or time-consuming operations

        System.out.println("GAME START!");

        //o69myRunnable myRunnable = new o69myRunnable();
        //Thread thread = new Thread(myRunnable);
        // OR
        //not create a named runnable object, use anonymous object
        Thread thread1 = new Thread(new MyRunnable_69("PING"));
        Thread thread2 = new Thread(new MyRunnable_69("PONG"));
        //會同時執行
        thread1.start();
        thread2.start();

        //用join讓main thread等其他thread結束後再繼續執行
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("thread was interrupted");
        }

        System.out.println("GAME OVER!");

    }
}
