//慣用用法, 照英文字母順序
public class Box_66<T, U> {

    //寫好邏輯, 但不先定義item是什麼, 可以自由接收不同dataType
    T item;
    U price;

    public void setItem(T item, U price){
        this.item = item;
        this.price = price;
    }

    public T getItem(){
        return this.item;
    }

    public U getPrice(){
        return this.price;
    }
}
