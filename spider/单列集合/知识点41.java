package 单列集合;

import java.util.Iterator;
import java.util.TreeSet;

public class 知识点41 {
    public static void main(String[] args) {
        /*
        TreeSet:不重复 无索引 可排序
        可排序:默认小到大排序
        底层:基于红黑数据结构实现排序,增删改查都良好

        * */

        /*
        * 存储整数且排序
        * */

        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(9);
        treeSet.add(8);
        treeSet.add(7);
        treeSet.add(6);
        treeSet.add(5);
        treeSet.add(4);
        treeSet.add(3);
        treeSet.add(2);
        treeSet.add(1);
        System.out.println(treeSet);//默认排序了
        System.out.println("\n............\n");
        //三种遍历
        //迭代器
        Iterator<Integer> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next());
        }
        System.out.println("\n............\n");
        //for+
        for (Integer i : treeSet) {
            System.out.print(i);
        }
        System.out.println("\n............\n");
        //Lambda
        treeSet.forEach(( integer)->
                System.out.print(integer)

        );
    }
}
