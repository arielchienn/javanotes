import java.util.Timer;
import java.util.TimerTask;

public class TimerTasks_64 {
    public static void main(String[] args) {

        // timer = class that schedules tasks at specific times or periodically
        // useful for: sending notifications, scheduled updates, repetitive actions

        // timerTask = represents the task that will be executed by the timer
        // you will extend the timerTask class to define your task
        // create a subclass of timerTask and @Override run()

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {

            int count = 3;

            @Override
            public void run() {
                System.out.println("hello!");
                count--;
                if(count <= 0 ){
                    System.out.println("task complete");
                    //停止timer
                    timer.cancel();
                }
            }
        };

        //(要執行的任務, delay時間)
        //timer.schedule(task, 3000);

        //periodically(要執行的任務, delay, period)
        timer.schedule(task, 0,1000);


    }
}
