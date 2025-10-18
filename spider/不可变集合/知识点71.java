package 不可变集合;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class 知识点71 {
    public static void main(String[] args) {
        //collect 收集数据流中的数据到集合中(list,Set,Map)

        //收集所有女性到list集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"吉航程-男-23","吉妮妮-女-1","冯国梅-女-23","吉航程儿子-男-100");
        List<String> girl = list.stream().
                filter(x -> x.split("-")[1].equals("女")).
                collect(Collectors.toList());
        System.out.println(girl);

        System.out.println("===================================");
        //所有的男性收集在Set集合中
        Set<String> boy = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println(boy);
        //list集合可以重复 Set集合不可以重复 可以用来去重

        //收集所有的女性要Map集合中
        //谁为键 谁为值?
        //键:名字 值:年纪

        //toMap:参数1键的生成规则 参数2值的生成规则
        //参数一:
        //Function里的两个泛型 1表示流中的数据类型 2表示Map集合中键的数据类型
        //方法apply形参:依次表示流里面每一个数据
        //方法体:生成键的代码,
        //返回值:已经生成的键

        //参数二:
        //Function里的两个泛型 1表示流中的数据类型 2表示Map集合中值的数据类型
        //方法apply形参:依次表示流里面每一个数据
        //方法体:生成值的代码,
        //返回值:已经生成的值
        Map<String, Integer> girlMap = list.stream().
                filter(x -> x.split("-")[1].equals("女")).
                collect(Collectors.toMap(new Function<String, String>() {
                    @Override
                    public String apply(String s) {
                        String string = s.split("-")[0];
                        return string;
                    }
                }, new Function<String, Integer>() {
                    @Override
                    public Integer apply(String s) {
                        return Integer.parseInt(s.split("-")[2]);
                    }
                }));
        System.out.println(girlMap);
        //如果收集在map集合中键不能重复 不然会报错的
        //太复杂了 改Lambda
        Map<String, Integer> boym =
                list.stream().
                        filter(y -> "男".equals(y.split("-")[1])).
                        collect(Collectors.toMap(u -> u.split("-")[0], u -> Integer.parseInt(u.split("-")[2]) ));
        System.out.println(boym);

    }
}
