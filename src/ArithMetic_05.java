public class ArithMetic_05 {

    public static void main(String[] args) {

        int x = 10;
        int y = 3;
        int z;

        z = x / y;
        System.out.println("10/3 = " + z);

        //餘數
        z = x % y;
        System.out.println("10%3 = " + z);

        //x = x + y
        //x += y 先做x + y，再把值放回x

        //increment & decrement operator
        x++;
        x--;

        // order of operations [P E M D A S]
        // parentheses ()
        // exponent 指数
        // Multiplication *
        // Division /
        // Addition +
        // Subtraction -

    }
}
