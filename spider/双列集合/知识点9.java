package 双列集合;

import java.util.Comparator;
import java.util.TreeMap;

public class 知识点9 {
    public static void main(String[] args) {
        //TreeMap和TreeSet底层一样都是红黑树结构
        //特点:键决定 不重复 无索引 可排序
        //默认小->大,代码书写和比较方式和TreeSet一样


        //要求: 键表示id 值表示商品名称 要求id的升序排列和降序排列
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1,"丝袜");
        map.put(2,"瑜伽裤");
        map.put(3,"舞蹈服");
        System.out.println(map);//默认id升序
        TreeMap<Integer, String> map1 = new TreeMap<>(new Comparator<Integer>() {

            @Override
            public int compare(Integer o1, Integer o2) {
               return o2 - o1;
            }
        });
        map1.put(1,"丝袜");
        map1.put(2,"瑜伽裤");
        map1.put(3,"舞蹈服");
        System.out.println(map1);//用Comparto比较器写的降序规则






    }
}
