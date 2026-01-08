public class Generics_66 {
    public static void main(String[] args) {

        // Generics = a concept where you can write a class, interface, or method
        // that is compatible with different data types
        // <T> type parameter (placeholder that gets replaced with a real type)
        // <String> type argument (specifies the type)

        //要create object時再指定dataType
        //要用Integer不能用int, type argument cannot be a primitive type
        Box_66<String, Integer> box= new Box_66<>();

        box.setItem("banana", 100);
        System.out.println(box.item);
        System.out.println(box.price);
    }
}
