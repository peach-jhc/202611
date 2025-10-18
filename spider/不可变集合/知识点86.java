package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.IntFunction;

public class 知识点86 {
    public static void main(String[] args) {
        /*引用数组的构造方法
        * 格式:数据类型[]::new
        * 例:int[]::new
        * 练习:集合中收集一些数据,放入数组中(创建数组以上方式)
        * */
        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5, 6, 7, 8, 9);
        //数组(匿名内部类)
        Integer[] array = list.stream().toArray(new IntFunction<Integer[]>() {
            @Override
            public Integer[] apply(int x) {
                return new Integer[x];
            }
        });
        System.out.println(array[0]);
        //数组(以上方式)
        //细节:数组的类型,要和流中数据的类型保持一致
        Integer[] array1 = list.stream().toArray(Integer[]::new);
        System.out.println(array1[8]);


    }
}
