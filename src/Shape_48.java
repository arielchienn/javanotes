public abstract class Shape_48 {

    //如果定成abstract method, child一定要用這個method
    abstract double area();

    //concrete method不override也不會出錯, child可以直接用
    void test(){
        System.out.println("test");
    }
}
