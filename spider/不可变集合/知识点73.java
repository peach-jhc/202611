package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class 知识点73 {
    public static void main(String[] args) {
        //定义一个集合,添加数据1,2,3,4,5,6,7,8,9,10
        //过滤奇数,留下偶数,且将结果存在list集合中

        List<Integer> integers = new ArrayList<>();
        Collections.addAll(integers, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> oushu = integers.stream().
                filter(s -> s % 2 == 0).
                collect(Collectors.toList());
        System.out.println(oushu);
    }
}
