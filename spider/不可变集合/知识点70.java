package 不可变集合;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntFunction;

public class 知识点70 {
    public static void main(String[] args) {
        //toArray():收集数据流中的数据 放在数组中
        //空参
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼");
        Object[] array = list.stream().toArray();
        System.out.println(Arrays.toString(array));

        //InFunction泛型:具体类型的数组
        //apply形参:表示数据流中的个数 要和数组保持一致
        //apply的返回值:具体类型的数组
        //方法体:就是创建数组
        String[] array1 = list.stream().toArray(new IntFunction<String[]>() {
            @Override
            public String[] apply(int value) {
                return new String[value];
            }
        });
        System.out.println(Arrays.toString(array1));
        
        //toArray方法的参数:负责创建一个指定类型数组
        //toArray方法的底层:会依次得到流里面每个数据,且把数据放在数组中
        //toArray方法的返回值:就是一个装着流里面所有数据的数组

        System.out.println("...........");
        //太复杂 改Lambda
        String[] array2 = list.stream().toArray(s -> new String[s]);
        System.out.println(Arrays.toString(array2));
    }
}
