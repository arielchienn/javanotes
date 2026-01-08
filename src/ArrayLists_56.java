import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists_56 {
    public static void main(String[] args) {

        // arrayList = a resizeable array that stores objects (autoboxing)
        // arrays are fixed in size, but arraylists can change

        //ArrayList<dataType> list = new ArrayList<可以省略不填>();
        ArrayList<Integer> list = new ArrayList<>();

        //加入
        list.add(3);
        list.add(2);
        list.add(1);
        System.out.println(list);

        //移除
        list.remove(0);
        System.out.println(list);

        //設定值(值, index)
        list.set(0, 100);
        System.out.println(list);

        //取值
        System.out.println(list.get(0));

        //arrayList len
        System.out.println(list.size());

        //sort
        Collections.sort(list);
        //print出每個值
        for(int num : list){
            System.out.println(num);
        }
    }
}
