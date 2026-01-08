public class WrapperClasses_55 {

    public static void main(String[] args) {

        // wrapper classes = allow primitive values (int, char, double, boolean)
        // to be used as objects. "wrap them in an object"
        // generally, don't wrap primitives unless you need an object
        // allows use of collections framework and static utility methods

        //autoboxing
        //概念有點像Integer a = new Integer(123), 轉成object後有很多function可以用
        //directly assigning these primitives into an object using a wrapper class
        //就像String a = "123"
        Integer a1 = 123;
        Double b1 = 3.14;
        Character c1 = '$';

        //unboxing
        //轉回int形式
        int x = a1;

        //convert a primitive data type into a string
        String a = Integer.toString(123);
        String b = Double.toString(3.14);
        String c = Character.toString('a');
        String d = Boolean.toString(false);

        //String -> others
        int a2 = Integer.parseInt("123");
        double b2 = Double.parseDouble("3.14");
        char c2 = "pizza".charAt(0);
        boolean d2 = Boolean.parseBoolean("true");


        char a3 = 'U';
        //檢查是否為letter
        System.out.println(Character.isLetter(a3));
        //檢查是否大寫
        System.out.println(Character.isUpperCase(a3));



    }
}
