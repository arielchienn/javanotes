public class EnterUserInputIntoAnArray_32 {

    public static void main(String[] args) {

        //空array, 這時array的長度會是0
        String[] empty = {};
        //因為長度0沒辦法在事後給他值, empty[0] = "pizza"會報錯

        //初始化 = new [dataType][length]
        String[] foods = new String[3];

        //或是不指定長度, 先定義, 取得長度值再指定長度
        String[] drinks;
        int size = 5;
        drinks = new String[size];

    }

}
