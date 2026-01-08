public class Interface_49 {
    public static void main(String[] args) {

        // interface = a blueprint for a class that specifies a set of abstract methods
        // that implementing classes MUST define
        // supports multiple inheritance-like behavior

        // 一般狀況class只能有一個parent, 但用interface可以像有好幾個parent

        Fish_49 fish = new Fish_49();
        fish.flee();
        fish.hunt();
    }
}
