public class OOP_39 {

    public static void main(String[] args) {

        // object就像身邊的物品
        // ex: 人可以holds身高、體重, 做吃、跑、跳等動作
        // object = an entity that holds data (attributes)
        // and can perform actions (methods)
        // It is a reference data type
        // 把object的資料存在Heap這個地方

        // class : blueprint to create objects

        //[className] [object名稱] = new [className()];
        Car_39 car = new Car_39();
        // 因為object是reference data type, 這裡會print位置出來
        System.out.println(car);

        // 使用object內的東西要用dot operator .
        System.out.println(car.make);

        // 改attribute內容
        car.make = "toyota";
        System.out.println(car.make);

        car.start();

    }

}
