package 单列集合;

public class 知识点37 {
    public static void main(String[] args) {
        //HashSetJDK8-底层原理
        /*
        1.创建一个默认长度16数组名为table,默认扩容大于了0.75table,就*2扩容
        2.根据元素的哈希值算出应存入的位置
        3.如果是null,存入,如果已有元素则调用equals方法比较,一样的不存, 不一样存入数组形成链表
        4.JDK8以前:新元素存入数组 老元素挂在新元素后面 JDK8+:新元素直接挂在老元素后面
        5.JDK8以后链表长度超过8,且数组长度超过64,自动转为红黑树
        6.如果集合存入的自定义对象 Student Animal啊之类的,必须重写hashcode和equals方法
        不然比较的是地址了


        * */
    }
}
