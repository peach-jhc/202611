package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class 知识点85 {
    public static void main(String[] args) {
        //使用类名引用成员方法
        //格式:类名::Substring

        /*规则(3不一样)
         1.需要函数是接口(一样)
         2.被引用方法必须存在(一样)
         3.被引用方法的形参,需要跟抽象方法的第二个形参到最后一个形参保持一致,返回值需要保持一致.(不一样)
         4.被引用的方法需要满足当前需求(一样)
         */

        /*
         * 3.详细解释:
         * 第一个参数:表示被引用方法的调用者,决定了可以引用哪些类中的方法
         * 在stream流中,第一个参数一般都表示流里面的每一个数据
         * 假设流里面的数据是字符串,name使用这种方式引用,就只能引用String这个类中的方法
         * 第二个到最后一个参数:
         * 跟被引用方法的形参保持一致,如果没有第二个参数,
         * 说明被引用的方法需要是无参的成员方法
         * */

        //局限性:不能引用所有类中的成员方法
        //能引用的和抽象方法的第一个形参有关,这个参数是什么类型
        //就只能引用这个类中的方法


        //练习:集合里面添加一些字符串,要求变成大写输出
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "jh和c");
        //变成大写输出(匿名内部类写法)
        list.stream().map(new Function<String, String>() {
            @Override
            public String apply(String s) {
                return s.toUpperCase();
            }
        }).forEach(System.out::println);
        //变成大写输出(方法引用)
        list.stream().map(String::toUpperCase).forEach(System.out::println);
        //map(String::toUpperCase):
        //拿着流里面的每一个数据去调用Stream类中的toUpperCase方法,方法的返回值就是转换之后的结果

    }
}
