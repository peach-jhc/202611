package 单列集合;

import java.util.ArrayList;
import java.util.List;

public class 知识点20 {
    public static void main(String[] args) {
        //list集合:有序(存取有序) 有索引(可通过索引操作元素) 可重复(元素可重复)
        //继承了collection所有方法  但是多了很多索引操作
        //add(索引,元素):在集合中的指定位置添加元素
        //remove(索引,元素):在集合中的指定位置删除元素 返回被删除的元素
        //set(索引,元素):在集合中的指定位置修改元素 返回被修改的元素
        //get(int index):返回该处索引的元素

        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        System.out.println(list);
        System.out.println("-------------------------");
        System.out.println("add(索引,元素):在集合中的指定位置添加元素\n在一索引添加qqq");
        list.add(1,"qqq");
        System.out.println(list);//原来索引上的元素会依次往后移

        System.out.println("-------------------------");
        System.out.println("remove(索引,元素):在集合中的指定位置删除元素 返回被删除的元素");
        String remove = list.remove(0);
        System.out.println(remove);//返回被删除的元素a
        System.out.println(list);
        //remove扩展在知识点21

        System.out.println("-------------------------");
        System.out.println("set(索引,元素):在集合中的指定位置修改元素 返回被修改的元素\n把qqq改成a");
        String a = list.set(0, "a");
        System.out.println(a);//返回被更改的元素qqq
        System.out.println(list);

        System.out.println("-------------------------");
        System.out.println("get(int index):返回该处索引的元素");
        String string = list.get(0);
        System.out.println(string);//返回获取到元素



    }
}
