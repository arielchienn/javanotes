import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception_57 {
    public static void main(String[] args) {

        // exception = an event that interrupts the normal flow of a program
        // (dividing by zero, file not found, mismatch input type)
        // surround any dangerous code with a try{} block
        // try{}, catch{}, finally{}(可選)

        // 可以定義在外面, 也可以放在try()裡面
        // 放在try()裡面的話java會自動幫忙關scanner
        // Scanner scanner = new Scanner(System.in);

        try (Scanner scanner = new Scanner(System.in)) {
            int number = scanner.nextInt();
        } catch (ArithmeticException e) {
            //user可以清楚知道是哪出問題
            System.out.println("can't divide by zero");
        } catch (InputMismatchException e) {
            System.out.println("輸入的不是數字");
        } catch (Exception e) {
            //safety net
            System.out.println("泛指所有exception");
        }
        finally {
            //適合用於clean up program
            //可以用在try開檔, finally關檔
        }



    }
}
