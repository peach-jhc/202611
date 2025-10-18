package 不可变集合;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class 知识点57 {
    public static void main(String[] args) {
        //双列 集合获取Stream

        //1.创建集合
        HashMap<Object, Object> map = new HashMap<>();
        map.put("吉航程",1);
        map.put("冯国梅",2);
        map.put("吉妮妮",3);
        map.put("吉波比",4);
        map.put("吉如意",5);

        //2.获取Stream流 就是把键放入单列集合 然后按单列集合的方式获取
        map.keySet().stream().forEach(s-> System.out.println(s))

;
    //3.第二种方式 就是把键值对对象放入单列集合 然后按单列集合的方式获取Stream流
        map.entrySet().stream().forEach(s-> System.out.println(s));
    }
}
