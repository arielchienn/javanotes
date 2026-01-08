public class Constructors_40AndOverloaded_41 {

    // constructors = a special method to initialize objects
    // you can pass arguments to a constructor
    // and set up initial values
    // 沒傳參數的話每個object創出來都會長一樣

    public static void main(String[] args) {

        Car_40 car1 = new Car_40("Toyota", 2025, 27);
        Car_40 car2 = new Car_40("AAA", 2050, 11);
        Car_40 car3 = new Car_40("jay");
        Car_40 car4 = new Car_40();

        System.out.println(car1.age + " " + car1.year);
        System.out.println(car2.age + " " + car2.year);
        car1.drive();
        car2.drive();
        car3.drive();
        car4.drive();
    }
}
