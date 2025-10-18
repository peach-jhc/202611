package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.function.Function;

public class 知识点77 {
    public static void main(String[] args) {
        //方法引用的分类:静态 成员 构造


        //引用静态方法
        //格式:类名::静态方法
        //例:Integer::parseInt

        //练习
        //集合中有:"1","2","3","4","5",要求把他们变成Int型
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"1","2","3","4","5");
        list.stream().map(new Function<String,Integer>() {
            @Override
            public Integer apply(String s) {
                int i = Integer.parseInt(s);
                return i;
            }
        }).forEach(System.out::println);
        System.out.println("============");
        //满足以上要求 的方法引用
        list.stream().map(Integer::parseInt).forEach(System.out::println);

    }
}
