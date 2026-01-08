public class Varargs_34 {

    public static void main(String[] args) {

        // varargs = allow a method to accept a varying # of arguments
        // makes methods more flexible, no need for overloaded methods
        // java will pack the arguments into an array
        // ... (ellipsis)
        // 不用寫很多個不同arguments的overload method!

        add(1, 2, 3, 4, 5);
    }

    //[methodName]([dataType]... arrayName)
    //把傳進來的參數自動包成array!
    static void add(int... numbers){
        System.out.println(numbers[0] + " " + numbers[1]);
    }

}
