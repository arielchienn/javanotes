public class VariableScope_28 {

    //class級別可以在method裡使用
    //在外面走路的人, 在房子裡的method往外看就可以看到, 但房子內的人互相看不見
    static int x = 2; //class

    public static void main(String[] args) {

        // variable scope = where a variable can be accessed
        // local or class

        //在method內被定義的是local變數
        //只能在該method內使用
        int x = 1; //local
        //如果在method裡重新定義x, 還是會以method的為主
        System.out.println(x);

    }
}
