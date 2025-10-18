package 单列集合;

import java.util.ArrayList;
import java.util.Collection;

public class 知识点18 {
    public static void main(String[] args) {
        //增强for循环
        //底层就是一个迭代器,为了简化迭代器代码书写,JDK5出现的,原理就是一个iterator迭代器
        //所有的单列集合和数组才可以用增强for循环来遍历
        //格式:for(元素数据类型 变量名:数组/集合)
        Collection<String> coll=new ArrayList<>();
        coll.add("a");
        coll.add("b");
        coll.add("c");
        coll.add("d");
        //str表示集合的每一个变量
        for(String str:coll){
            System.out.println(str);
        }
        //快捷书写方式:集合名字点for
        coll.forEach(System.out::println);


        //细节:使用增强for循环的时候,,更改里面的s,不会更改集合的内容
        //s只是一个第三方变量而已












    }
}
