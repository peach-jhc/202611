package 单列集合;

import java.util.ArrayList;
import java.util.List;

public class 知识点21 {
    public static void main(String[] args) {
        //list系列集合中两个删除方法
        //1.直接删除元素
        //2.通过索引删除元素

        //1.创建集合且添加元素
        List<Integer>list = new ArrayList<Integer>();
        list.add(1);
        list.add(2);
        list.add(3);
        //2.删除元素
        list.remove(1);
        System.out.println(list);//删除的是1索引,不是1元素
        //为什么?  因为在调用方法的时候,如果方法出现重载现象
        //优先调用,实参和形参一致的那个方法

        //手动装箱
        Integer i= Integer.valueOf(1);
        list.remove(i);
        System.out.println(list);


    }
}
