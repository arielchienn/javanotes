public class ArrayOfObjects_42 {

    public static void main(String[] args) {

        Car_40 car1 = new Car_40("Toyota", 2025, 27);
        Car_40 car2 = new Car_40("AAA", 2050, 11);
        Car_40 car3 = new Car_40("jay");
        Car_40 car4 = new Car_40();

        //dataType = clasName
        //o40car[] carlist = new o40car[4];
        Car_40[] carlist = {car1, car2, car3, car4};

        //也可以在create object array的時候同時new object
        //anonymous object(不命名object)
        //如果要取用特定的anonymous object要怎麼指定(?問題)
        Car_40[] carlist2 = {new Car_40(), new Car_40("test")};

        //寫for(Object car :carlist)是錯的, 要用Car_40才對!
        for(Car_40 car: carlist){
            System.out.println(car.make);
        }
    }
}
