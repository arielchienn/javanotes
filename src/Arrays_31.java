import java.util.Arrays;

public class Arrays_31 {

    public static void main(String[] args) {

        // array = a collection of values of the same data type
        // *think of it as a variable that can store more than 1 value

        //要是同個dataType!!
        //[dataType] [name] = {成員1, 成員2};

        String[] fruits = {"apple", "orange", "coconut"};
        //[reference]直接print會顯示出array address
        //[Ljava.lang.String;@1b6d3586
        System.out.println(fruits);

        //改變內容
        fruits[0] = "banana";

        //print的時候要指定index
        System.out.println(fruits[0]);

        //長度
        int length = fruits.length;

        //enhanced for loop (for each loop) : 走過每個array的成員
        //for(該array的dataType 自訂變數 : arrayName])
        for(String fruit : fruits){
            System.out.print(fruit + " ");
        }
        System.out.println();

        //sort array
        //import java.util.Arrays;
        Arrays.sort(fruits);
        for(String fruit : fruits){System.out.print(fruit + " ");}
        System.out.println();

        //fill, 用該值填滿array
        Arrays.fill(fruits, "pineapple");
        for(String fruit : fruits){System.out.print(fruit + " ");}
        System.out.println();


    }
}
