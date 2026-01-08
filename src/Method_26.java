public class Method_26 {

    public static void main(String[] args)  {

        // method = a block of reusable code that is executed when called ()

        String name = "ako";
        int age = 26;
        int number = 3;
        //各method的變數不能相通, 就像不能從自家看到別人家裡面 --> pass argument
        //就像互相打電話一樣
        happyBirthday(name, age);
        System.out.println(square(number));
        System.out.println(fullName(name));

    }

    //[return type] [the name of the method]
    //outside the main()
    //通常不用加static, 但因為要從static的main() call所以要加
    //method接收argument, 需要parameter, 不用和argument名字一樣但一樣比較好讀, [dataType name]
    //datatype & order要一致
    static void happyBirthday(String name, int age){
        System.out.println("happy birthday!" + name + age);
    }

    //return
    //[要return東西的datatype][method name](parameter)
    static double square(double number){
        return number * number;
    }

    static String fullName(String name){
        return name +"*" + name;
    }

}
