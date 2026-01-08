public class PolyMorphism_50 {
    public static void main(String[] args) {

        // polymorphism = "POLY" = "MANY"
        //                "MORPH" = "SHAPE"
        // objects can identify as other objects.
        // objects can be treated as objects of a common superclass

        // ex:狗可以被定義成狗
        // 但狗也可以被定義成動物

        Car_50 car = new Car_50();
        Bike_50 bike = new Bike_50();

        //datatype:vehicle的array
        //因為extend同個東西所以可以算成同種!
        //poly可以用在abstract-extend也可以用在interface-implement
        Vehicle_50[] vehicles = {car, bike};

        for(Vehicle_50 vehicle : vehicles){
            vehicle.go();
        }

    }
}
