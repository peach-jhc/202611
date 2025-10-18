package 各种排序;

import java.util.Arrays;

public class 知识点3 {
    public static void main(String[] args) {
        //Lambda表达式:函数式编程 强调去做什么 不是谁去做
        //格式:()->{}
        //()方法的形参
        //->固定格式
        //{}方法体

        //Lambda表达式可以用来简写匿名内部类书写
        //但是只能简化函数式接口的匿名内部类写法
        //函数式接口:有且仅有一个抽象方法的接口叫做函数式接口,可以加@FunctionalInterface注解
        Integer[]arr={5,1,4,6,9,2,3,};
       /* Arrays.sort(arr,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1-o2;
            }
        });*/
        Arrays.sort(arr,(Integer o1, Integer o2) ->{
                return o1-o2;
            }
        );//这个就是Lambda表达式

        System.out.println(Arrays.toString(arr));
    }
}
