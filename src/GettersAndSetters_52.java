public class GettersAndSetters_52 {
    public static void main(String[] args) {

        // they help protect object data and add rules for accessing or modifying them
        // GETTERS = methods that make a field READABLE
        // SETTERS = methods that make a field WRITEABLE

        Car_52 car = new Car_52("AAA", 100);

        //會出錯System.out.println(car.price);
        System.out.println(car.getModel() + car.getPrice());

        car.setPrice(200);
        System.out.println(car.getModel() + car.getPrice());


    }
}
