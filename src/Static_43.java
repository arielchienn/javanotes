public class Static_43 {

    public static void main(String[] args) {

        // static = makes a variable or method belong to the class
        // rather than to any specific object
        // commonly used for utility methods or shared resources

        Friend_43 friend1 = new Friend_43();
        Friend_43 friend2 = new Friend_43();

        //在main class使用static變數或method的時候前面加的是class名字的前墜
        Friend_43.showFriends();

        //utility methods: 比如Math
        //不用Math math1 = new Math()就可以用, 因為被定義成static了
        Math.round(3.99);

    }
}
