package 不可变集合;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class 知识点76 {
    public static void main(String[] args) {
        //方法引用:把已经有的方法拿过来用,当做函数接口中抽象方法的方法体

        //创建一个数组,需求:倒序排列
        Integer []arr={3,1,5,2,6,4,9,7,8};
        //匿名内部类
        Arrays.sort(arr,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        System.out.println(Arrays.toString(arr));
        //Lambda表达式(因为第二个参数是函数是接口所以可以用Lambda表达式)
        Arrays.sort(arr,(Integer o1, Integer o2)->{ return o2-o1;});
        System.out.println(Arrays.toString(arr));
        //简化Lambda表达式
        Arrays.sort(arr,( o1, o2)-> o2-o1);
        System.out.println(Arrays.toString(arr));
        //方法引用
        /*条件:
        1.引用出必须是函数式接口
        2.被引用的方法必须存在
        3.被引用的形参和返回值,要和抽象方法一样
        4.功能需要满足当前的要求
        */
        //用类名调用的,表示我要用知识点76里面的subtraction方法
        //把这个方法当做抽象方法的方法体
        //::方法引用符
         Arrays.sort(arr,知识点76::subtraction);
         System.out.println(Arrays.toString(arr));
    }
    //被引用的方法可以是Java写好的 也可以是自己写的 还可以是第三方工具类
    public static int subtraction(int num1, int num2) {
        return num2-num1;
    }
}
