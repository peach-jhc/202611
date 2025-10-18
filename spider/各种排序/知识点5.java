package 各种排序;

import java.util.Arrays;
import java.util.Comparator;

public class 知识点5 {
    public static void main(String[] args) {
        //省略核心:可推导,可省略
        //省略规则::
        //1.参数类型可不写
        //2.如果只有一个参数,参数类型可以省略,()也可以省略
        //3.如果Lambda表达式的方法体只有一行,大括号,分号,return可不写,但是要同时省略


        Integer[]arr={9,8,7,6,5,4,3,2,1};
        //1.匿名内部类写法
        Arrays.sort(arr,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return 0;
            }
        });
        //2.Lambda完整写法
        Arrays.sort(arr,(Integer o1,Integer o2)->{
            return o1-o2;
        });
        //3.Lambda省略写法
        Arrays.sort(arr,(o1, o2) -> o1-o2);


        System.out.println(Arrays.toString(arr));
    }
}
