import java.util.HashMap;

public class HashMaps_67 {
    public static void main(String[] args) {

        // hashmap = a data structure that stores key-value pairs
        // keys are unique, but values can be duplicated
        // does not maintain any order, but is memory efficient
        // hashmap<key, value>

        //HashMap<K, V>
        HashMap<String, Double> map = new HashMap<>();

        //新增
        map.put("apple", 0.50);
        map.put("orange", 0.10);
        map.put("coconut", 1.00);

        //刪除
        map.remove("apple");

        //取value的值
        map.get("orange");

        //檢查是否有這個key
        map.containsKey("banana");

        //檢查是否有這個value
        map.containsValue(1.00);

        //取hashmap的size
        map.size();

        //直接print出map
        System.out.println(map);
        //用for loop整理過後再print
        //.keySet()可以取所有的key
        for(String key : map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }


    }
}
