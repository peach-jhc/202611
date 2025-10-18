package 单列集合;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class 知识点22 {
    public static void main(String[] args) {
        //list遍历方式(5种)
        //1.迭代器
        //2.列表迭代器
        //3.增强for循环
        //4.Lambda表达式
        //5.普通for循环


        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println("------------------");
        System.out.println("1.迭代器");
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("\n");
        System.out.println("------------------");
        System.out.println("3.增强for循环");
        for (Integer integer : list) {
            System.out.println(integer);
        }
        System.out.println("\n");
        System.out.println("------------------");
        System.out.println("4.Lambda表达式");
        list.forEach( integer ->
                System.out.println(integer)

        );

        System.out.println("\n");
        System.out.println("------------------");
        System.out.println("5.普通for循环");
        //核心:利用size方法和get方法的结合,利用索引获取集合中的每一个元素
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("\n");
        System.out.println("------------------");
        System.out.println("2.新知识:列表迭代器");

        //按老规矩获取一个列表迭代器,可以增加元素
        ListIterator<Integer> it = list.listIterator();
        ListIterator<Integer> integerListIterator = list.listIterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (next==2) {
                it.add(999999);
            }
            System.out.println(next);

        }
        System.out.println(list);
        System.out.println("--------总结----------");
        //使用场景
        //迭代器:如果在遍历的过程中需要删除元素,使用
        //列表迭代器:如果在遍历的过程中需要添加元素,使用
        //Lambda和+for:仅仅遍历
        //for:遍历的时候想要操作索引,使用

    }
}
