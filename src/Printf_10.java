public class Printf_10 {

    public static void  main(String[] args) {

        //printf() = is a method used to format output
        //%[flags][width][.precision][specifier-character]

        String name = "Ako";
        char firstLetter = 'A';
        int age = 26;
        double height = 154.9384;
        boolean isStudent = true;

        //souf
        //printf不會換行, 要自己加

        //[flags]
        //"% + specifier-character" + , + variable name

        //String(%s)
        System.out.printf("Hello %s\n", name);
        //double(%f)
        System.out.printf("You're %f cm tall\n", height);
        //boolean(%b)
        System.out.printf("Student: %b\n", isStudent);

        //char(%c) + int(%d) 多個組合
        System.out.printf("Your name start with %c and you're %d years old\n", firstLetter, age);

        //[.precision]
        height = 0.54;
        //小數點表示0-2位
        //自動4捨5入
        System.out.printf("You're %.0f cm tall(.0)\n", height);
        //把0.04捨掉
        System.out.printf("You're %.1f cm tall(.1)\n", height);
        System.out.printf("You're %.2f cm tall(.2)\n", height);

        height = 0.45;
        //小數點表示0-2位
        System.out.printf("You're %.0f cm tall(.0)\n", height);
        //把0.05進位
        System.out.printf("You're %.1f cm tall(.1)\n", height);
        System.out.printf("You're %.2f cm tall(.2)\n", height);

        //[specifier-character]
        // + = output a plus or negative sign
        // , = comma grouping separator(千位加逗號)
        // ( = negative numbers are enclosed in ()
        // space = display a minus if negative, space if positive

        double price1 = 1000000.1111;
        double price2 = -200000.2222;

        // + ,
        System.out.printf("%+,.2f\n", price1);
        System.out.printf("%+,.2f\n", price2);
        // (
        System.out.printf("%(,.2f\n", price2);
        // space
        System.out.printf("% ,.2f\n", price1);
        System.out.printf("% ,.2f\n", price2);

        //[width]
        //0 = zero padding;
        //number = right justified padding;
        //negative number = left justified padding;

        int id1 = 01;
        int id2 = 234;

        //04: zero padding, max len 4
        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);

        //4
        System.out.printf("%4d\n", id1);
        System.out.printf("%4d\n", id2);

        //-4
        System.out.printf("%-4d\n", id1);
        System.out.printf("%-4d\n", id2);
    }
}
