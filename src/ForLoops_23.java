public class ForLoops_23 {

    //throws InterruptedException
    public static void main(String[] args) throws InterruptedException {

        //for loop = execute some code a CERTAIN amount of time

        int start = 10;

        //for(初始counter ; 終止條件 ; step)
        for(int i = start; i > 0 ; i--){
            System.out.println(i);
            //program會停止1秒鐘
            Thread.sleep(1000);
        }

        System.out.println("happy new year!");

    }

}
