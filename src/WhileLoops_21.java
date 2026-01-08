import java.util.Scanner;

public class WhileLoops_21 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String response = "";
        int age = 0;

        //判斷為真會永久做這個loop
        //!string1.equals(string2)傳回值：如果兩個字串的內容不相等。這是比較字串內容的正確方法。
        while(!response.equals("Q")){
            System.out.print("Press Q to exit: ");
            response = scanner.next().toUpperCase();
        }

        do{
            System.out.print("Enter age: ");
            age = scanner.nextInt();
        }while(age <= 0);

        System.out.println(age + "years old");

        //不可以用!=來比較字串
        //!=會比較字串的instance
        /*
        string1 != string2: 2つの文字列オブジェクトが異なるインスタンスである場合にtrueを返します。
        多くの場合、equals()メソッドで比較すべきです。

        String str1 = new String("hello");
        String str2 = new String("hello");
        String str3 = "hello";

        // 内容が等しくないので、trueが返る
        System.out.println(str1.equals(str2)); // false
        // 内容が等しいので、trueが返る
        System.out.println(!str1.equals(str2)); // true

        // 参照が異なるので、trueが返る
        System.out.println(str1 != str2); // true

        // 文字列リテラルは同じインスタンスを指すため、falseが返る
        System.out.println(str1 != str3); // true


        do{
            System.out.print("Press A to exit: ");
            response = scanner.next().toUpperCase();
        }while(response != "A");

        */


        scanner.close();

    }
}
