package 不可变集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class 知识点56 {
    public static void main(String[] args) {
        //Stream流:
        //单列集合:collection默认方法里可以使用Stream
        //双列集合:无 需要KeySet() 或者entrySet()转换
        //数组:用Arrays工具类中的静态方法
        //一堆同类的零星数据:Stream接口中的静态方法

        //单列 集合获取Stream流  就是集合.Stream..
        ArrayList <String>list = new ArrayList<>();
        Collections.addAll(list,"吉航程","是一个","大帅逼");
        //这就是一条流水线且把集合中的数据放在流水线上
        Stream<String> stream = list.stream();
        //使用终结方法打印一下流水线上的所有数据
        stream.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                //s:流水线上的每一个数据
                System.out.println(s);
            }
        });
        System.out.println("==================================");
        //但是一般我们用链式编程 一行代码搞定
        list.stream().forEach(s->System.out.println(s));


    }
}
