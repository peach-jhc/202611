package 双列集合;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.BiConsumer;

public class 知识点2 {
    public static void main(String[] args) {
        //遍历方式三种
        //1.键找值
        //2.键值对
        //3.Lambda表达式
        System.out.println("--1.键找值--");


        Map<String ,String> m=new HashMap<>();
        m.put("吉航程","冯国梅");
        m.put("杨过","小龙女");
        m.put("郭靖","黄蓉");
        //把所有的键,放在一个单列集合中keySet()
        Set<String> strings = m.keySet();
        //遍历单列集合(迭代器)得到每个键
        Iterator<String> iterator = strings.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            //用键获得值 m.get(key)
            String Value = m.get(s);
            System.out.println(Value);
        }


        System.out.println("--2.键值对--");

        //通过一个方法获取所有的键值对对象,返回一个Set集合 entrySet()
        Set<Map.Entry<String, String>> entries = m.entrySet();
        //遍历entries集合,得到每个键值对
        for (Entry<String, String> entry : entries) {
            //利用entry调用get()方法获取每个键和每个值
            System.out.println(entry.getKey()+" == "+entry.getValue());
        }
        System.out.println("--3.Lambda表达式遍历--");
        //底层就是利用第二种方法进行遍历一次得到每一个键和值
        //再一次调用accept方法
        m.forEach((s, s2) ->
                System.out.println(s+" "+s2)

        );


    }
}
