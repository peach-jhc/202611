package 双列集合;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class 知识点4 {
    public static void main(String[] args) {
        //键值对,用其他两种方法遍历单列集合
        Map<String ,String> m=new HashMap<>();
        m.put("吉航程","冯国梅");
        m.put("杨过","小龙女");
        m.put("郭靖","黄蓉");
        //Lambda方式遍历
        Set<Map.Entry<String, String>> entries = m.entrySet();
        entries.forEach(System.out::println);
        System.out.println("......\n\n......");

        //迭代器方式遍历
        Iterator<Map.Entry<String, String>> iterator = entries.iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key+"="+value);
        }
    }
}
