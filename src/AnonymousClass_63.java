public class AnonymousClass_63 {
    public static void main(String[] args) {

        // anonymous class = a class that doesn't have a name. Can NOT be reused
        // add custom behavior without having to create a new class
        // often used for one time uses (TimerTask, Runnable, callbacks)

        // 要create一個新class而且只用一次很麻煩(ex:會講話的scooby doo)

        Car_54 car1 = new Car_54("toyota",2025, "v8");
        Car_54 car2 = new Car_54("toto",2025, "v8"){
            //不能新增變數或method
            //override不一樣的地方
            @Override
            void start(){
                System.out.println("toto is running");
            }
        };

        car2.start();

    }
}
