package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class 知识点66 {
    public static void main(String[] args) {
        //转换流中的数据
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程:23", "冯国梅:23", "吉妮妮:1");
        //需求:我只想获取年纪
        //String->Int

        //第一个类型是原本的
        //第二个是要转成的类型

        //apply形参s:依次表示流里面每一个数据
        list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                String[] split = s.split(":");
                String string = split[1];
                return Integer.parseInt(string);
            }
        }).forEach(System.out::println);
        //当map方法执行完毕之后 流上的数据就变成了整数
        //map里面是整体 打印的时候只是整数

        //有点复杂 改Lambda
        list.stream().map((s)-> {
                String[] split = s.split(":");
                String string = split[1];
                return Integer.parseInt(string);

        }).forEach(System.out::println);

        //还有点复杂 能合并
        list.stream().
                map(s->Integer.parseInt(s.split(":")[1])).
                forEach(System.out::println);

    }
}
