package 不可变集合;

import java.util.HashMap;
import java.util.Map;

public class 知识点53 {
    public static void main(String[] args) {
        //简化 创建>10对的Map不可变集合

        //1.创建一个普通的Map集合
        HashMap<String, String> map = new HashMap<>();
        map.put("1","2");
        map.put("2","3");
        map.put("3","4");
        map.put("4","5");
        map.put("5","6");
        map.put("6","7");
        map.put("7","8");
        map.put("8","9");
        map.put("9","10");
        map.put("10","11");
        map.put("19","0");


        Map<Object, Object> map1 = Map.ofEntries(map.entrySet().toArray(new Map.Entry[0]));
        //也太麻烦了 所以JDK10出现了Map.copyof();方法
        Map<String, String> map2 = Map.copyOf(map);
        //map1 map2都是不可变map集合

    }
}
