import java.util.Scanner;

public class UserInput_03 {

        public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);

            //COMMON ISSUE:先輸入數字類, 再輸入字串
            //輸入的時候的enter會被系統判斷成字串'\n'
            System.out.print("Enter your age: ");
            //讀int
            int age = scanner.nextInt();
            //讀double scanner.nextDouble();
            //讀boolean scanner.nextBoolean();
            System.out.println("You are " + age + " years old");
            //COMMON ISSUE解決方式: 放一個沒有輸入的scanner.nextLine();
            scanner.nextLine();

            System.out.print("Enter your name: ");
            //讀字串
            String name = scanner.nextLine();
            System.out.println("Hello," + name);

            System.out.print("Enter your full name: ");
            // 用next()會把空格後的東西去掉
            // 輸入ariel chien, chien會不見
            String fullName = scanner.next();
            System.out.println("Hello," + fullName);


            //用完要關起來才不會有錯
            scanner.close();
        }

}
