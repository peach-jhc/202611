package 不可变集合;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class 知识点52 {
    public static void main(String[] args) {
        //如果需要超过10个键值对对象,创建不可变Map集合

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
        //2.利用上面的数据获取一个不可变的集合

        //获取所有的键值对对象(Entry对象)
        Set<Map.Entry<String, String>> entries = map.entrySet();
        //把entries变成一个数组
        //Map.Entry[] array = entries.toArray(new Map.Entry[0]);
        Map.Entry[] arr = new Map.Entry[0];
        //toArray方法在底层会比较集合的长度和数组长度两者大小
        //如果集合长度>数组长度,那么数组放不下,此时会根据实际数据的个数,重新创建数组
        //反之放得下, 直接按数组成都,数组多的默认null
        Map.Entry[] array = entries.toArray(arr);

        //此时就是不可变的Map集合
        Map map1 = Map.ofEntries(array);
    }
}
