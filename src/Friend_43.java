public class Friend_43 {

        //所有的object會共用這個變數
        static int numOfFriends;

        //建了2個object所以會變2
        Friend_43(){
            numOfFriends++;
        }

        //在使用static變數的時候前面不能加this
        static void showFriends(){
            System.out.println("you have" + numOfFriends +"friends");
        }
}
