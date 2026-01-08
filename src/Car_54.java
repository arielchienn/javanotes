public class Car_54 {

    String model;
    int year;
    Engine_54 engine;

    Car_54(String model, int year, String engineType){
        this.model = model;
        this.year = year;
        //如果delete car, engine也不能使用
        this.engine = new Engine_54(engineType);
    }

    void start(){
        this.engine.start();
        System.out.println("the " + this.model + " is running");
    }

}
