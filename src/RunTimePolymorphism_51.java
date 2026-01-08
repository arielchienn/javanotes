import java.util.Scanner;

public class RunTimePolymorphism_51 {
    public static void main(String[] args) {

        // runtime polymorphism = dynamic polymorphism
        // when the method that gets executed as decided
        // at runtime based on the actual type of the object

        // declare a vehicle object but not instantiate it
        // 為何可以declare object?(問題)
        Vehicle_50 vehicle;

        Scanner scanner = new Scanner(System.in);
        System.out.println("type 1 for car, 2 for bike");
        int choice = scanner.nextInt();

        if(choice == 1){
            vehicle = new Car_50();
            vehicle.go();
        } else if (choice == 2) {
            vehicle = new Bike_50();
            vehicle.go();
        }


    }
}
