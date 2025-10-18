package 双列集合;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class 知识点3 {
    //键找值,用其他两种方法遍历单列集合
    public static void main(String[] args) {
        Map<String ,String> m=new HashMap<>();
        m.put("吉航程","冯国梅");
        m.put("杨过","小龙女");
        m.put("郭靖","黄蓉");
        //把所有的键,放在一个单列集合中keySet()
        Set<String> strings = m.keySet();
        //遍历单列集合(增强for)得到每个键
        for (String string : strings) {
            System.out.println(m.get(string));
        }
        System.out.println("-------------");
        //遍历单列集合(Lambda)得到每个键
       Set<String> strings1 = m.keySet();
       strings1.forEach(string -> {
           System.out.println(m.get(string));
       });
    }
}
