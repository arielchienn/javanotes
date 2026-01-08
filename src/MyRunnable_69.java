public class MyRunnable_69 implements Runnable{

    private final String text;

    MyRunnable_69(String text){
        this.text = text;
    }


    @Override
    public void run(){
        //在這邊寫所有想在second thread做的事
        for (int i = 1; i <= 5; i++){
            //迴圈跑5次, 1次停留1秒
            //也可以不用for loop直接設定等5秒, 用for loop只是要print訊息
            //java會建議放在try catch裡面(使用時機??問題)
            try {
                Thread.sleep(1000);
                //Thread.currentThread().getName()可以取得現在執行的thread的名字
                System.out.println(Thread.currentThread().getName() + " : " + text +  i);
            } catch (InterruptedException e) {
                System.out.println("thread was interrupted");
            }

            if(i==5){
                System.out.println("option2. time's up!");
                //結束後不想再讓user輸入/做main thread後的動作
                System.exit(0);
            }
        }

    }

}
