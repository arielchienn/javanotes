import java.util.Scanner;

public class Threading_69 {
    public static void main(String[] args) {

        // threading = allows a program to run multiple tasks simultaneously
        // helps improve performance with time-consuming operations
        // (File I/O, network communications, or any background tasks)

        // How to create a thread
        // Option 1. Extend the thread class (simpler but limited)
        // Option 2. Implement the Runnable interface (better)

        Scanner scanner = new Scanner(System.in);

        System.out.println("you have 3 seconds to enter your name");
        System.out.print("enter your name: ");

        // Option1, 直接在main thread裡面建thread, 但無法達到想要的效果
        // 只能等迴圈跑完才能繼續輸入名字
        for (int i = 1; i <= 3; i++){
            //迴圈跑5次, 1次停留1秒
            //也可以不用for loop直接設定等5秒, 用for loop只是要print訊息
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if(i==5){
                System.out.println("option1. time's up!");
            }
        }

        String name = scanner.nextLine();
        System.out.println("hello " + name);

        // Option2
        System.out.println("you have 5 seconds to enter your name");
        System.out.print("enter your name: ");

        MyRunnable_69 myRunnable = new MyRunnable_69("waiting...");
        Thread thread = new Thread(myRunnable);
        //damon thread will end when the main thread is over
        thread.setDaemon(true);
        thread.start();


        //如果thread被終止了(exit), scanner會close嗎?close的用意是啥(問題)
        scanner.close();

    }
}
