package 单列集合;

import java.util.ArrayList;
import java.util.Collection;

public class 知识点13 {
    public static void main(String[] args) {
        //Collection:是单列集合的祖宗,他的方法 单列集合都能继承使用的
        //add(E e):把给定的对象添加在集合里 返回boolean 告诉你是否添加成功
        //clear():清空集合
        //remove(E e):给定的对象删除 返回boolean 告诉你是否删除成功   返回boolean
        //contains(object obj):判断集合是否包含这个对象   返回boolean
        //isEmpty():判断集合是否为空  返回boolean
        //size()：返回集合种的元素个数 长度

        //注意:Collection是个接口,不能直接创建他的对象
        //所以我们学习他的方法,只能创建他实现类的对象 Arraylist
        System.out.println("add(E e):把给定的对象添加在集合里 返回boolean 告诉你是否添加成功");
        //多态方式创建:为了学习Collection中的方法
        //自己做练习按照之前的方式创建Arraylist list=new ......
        Collection<String> coll=new ArrayList<>();
        System.out.println(coll.add("吉航程"));
        coll.add("coke");
        //细节:如果往list里面添加 永远返回true 因为list集合可以允许元素重复
        //细节2:如果往set集合里面添加,如果添加不存在返回true 反之


        System.out.println("clear():清空集合");
        System.out.println(" coll.clear();");


        System.out.println("remove(E e):给定的对象删除 返回boolean 告诉你是否删除成功  删除元素不存在就是返回false");
        //因为Collection定义的是共性的方法,不能通过索引删除 只能通过元素删除
        System.out.println(coll.remove("吉航程"));



        System.out.println("contains(object obj):判断集合是否包含这个对象   返回boolean");
        System.out.println(coll.contains("coke"));
        //contains方法底层是依赖equals方法进行判断的
        //所以集合中存储的是自定义对象类,也想通过contains方法判断是否包含
        //所以在Javabean类中一定要重写equals方法


        System.out.println(" isEmpty():判断集合是否为空  返回boolean");
        System.out.println(coll.isEmpty());//false

        System.out.println(" size()：返回集合种的元素个数 长度");
        System.out.println(coll.size());//1


    }
}
