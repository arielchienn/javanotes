public class Car_52 {

    //在class內設為private, 其他class就不能直接讀到值
    //不想讓值被改也可以設為final
    private String model;
    private int price;

    Car_52(String model, int price){
        this.model = model;
        this.price = price;
    }

    //自己建getter method
    String getModel(){
        return this.model;
    }

    //可以加入邏輯再回傳
    String getPrice(){
        return "$" + this.price;
    }

    //自己建setter method
    void setPrice(int price){
        this.price = price;
    }
}

