public class Composition_54 {
    public static void main(String[] args) {

        // composition = represents a "part-of" relationship between objects
        // for example, an engine is "part-of" a car
        // allows complex objects to be constructed from smaller objects

        Car_54 car = new Car_54("Corvette" , 2025, "v8");

        System.out.println(car.model);
        //因為engine是object, 會print出路徑
        System.out.println(car.engine);
        //再加一個點access engine object裡面的變數
        System.out.println(car.engine.type);

        car.start();
    }
}
