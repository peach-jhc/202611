package 单列集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

public class 知识点19 {
    public static void main(String[] args) {
        Collection<String>coll=new ArrayList<>();
        coll.add("a");
        coll.add("b");
        coll.add("c");
        coll.add("d");
        coll.add("e");
        //匿名内部类方式遍历
        //底层:就是一个for循环遍历集合,依次得到每个元素
        //再传递给accept方法,S依次表示每个集合中的元素
        coll.forEach(
                new Consumer<String>() {
                    @Override
                    public void accept(String s) {
                        System.out.println(s);
                    }
                }
        );

        //Lambda表达式 ()->{}
        coll.forEach(s-> System.out.println(s));
        coll.forEach(s-> System.out.println(s));
        //总结:
        //collection是单列集合的底层接口
        //所有的方法被list和set方法共享
        //常见的成员方法:add,clear,remove,contains,isEmpty,size
        //三种遍历方式:
        //1.迭代器:在遍历过程中删除元素,用迭代器专属删除方法
        //2.增强for 或者Lambda表达式

    }
}
