package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.Predicate;

public class 知识点62 {
    public static void main(String[] args) {
        //Stream流的中间方法
        //过滤:filter
        //获取前面几个元素:limit
        //跳过前几个元素:skip
        //元素去重(hashCode和equals方法):distinct
        //合a和b两个流为一个流:concat
        //转换流中的数据类型:map

        System.out.println("------过滤-------");
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"吉航程","是一个","大帅逼");
        //过滤 把吉开头的留下来
        list.stream().filter(new Predicate<String>() {
            @Override
            public boolean test(String s) {
                //如果返回值为true 当前数据留下 反之
                //s表示流中的每个数据
                return  s.startsWith("吉");

            }
        }).forEach(s-> System.out.println(s));
        //匿名内部类太麻烦了 继续改进
        list.stream().filter(s->s.startsWith("吉")).forEach(s-> System.out.println(s));
        //注意1:中间方法是返回新的Stream流,原来的Stream流只能使用一次  建议使用链式编程
        //就是我把上面这个用变量接受  然后我继续用Stream对他编程 可以编程 但是如果我再想使用 就不行
        //所以反正都只能用一次  我为什么要用变量去记录他 直接使用链式编程就行了



    }
}
