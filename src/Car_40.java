public class Car_40 {

        //雖然說會先call constructor, 但順序應該是會先建好變數等等等才會call?(?問題)

        String make = "";
        int year = 0;
        int age = 0;
        boolean isCar = false;

        void drive(){
            System.out.println("I'm driving " + make + age);
        }

        // constructor: 創建object時自動call這個method
        // className([matching set of parameters]);
        Car_40(String make, int year, int c){
            //this指向現在正在使用的object = method內接收的變數
            //如果我現在create的是car1, 就等於car1.make = make
            this.make = make;
            this.year = year;
            //名稱不重複的話, 也可以不用this(?問題)
            age = c;
            this.isCar = true;
        }

        // overloaded constructors = allow a class to have multiple constructors
        // with different parameter lists
        // enable objects to be initialized in various ways

        Car_40(String make){
        this.make = make;
    }
        Car_40(){
        this.make = "no name";
    }

}
