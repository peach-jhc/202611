package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class 知识点78 {
    public static void main(String[] args) {
        //引用成员方法
        //格式:对象::成员方法


        /*
        * 练习:方法引用(引用成员方法)
        *需求:集合中有些名字,按照要求过滤数据
        * 数据:"张无忌","周芷若","赵敏","张三丰"
        * 要求:只要张开头的
        * */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无","周芷若","赵敏","张三丰");
        //list.stream().filter(s->s.startsWith("张")).filter(s->s.length()==3).forEach(System.out::println);
        list.stream().filter(new Predicate<String>() {
            @Override
            public boolean test(String s) {
                boolean b = s.startsWith("张") && s.length() == 3;
                return b;
            }
        }).forEach(System.out::println);
        System.out.println("================");
        //方法引用
        //其他类
        list.stream().filter(new 知识点79()::StringJudge).forEach(System.out::println);

        //本类 用this,但是静态没有this关键字 所以只能创建本类对象 再调用
        list.stream().filter(new 知识点78()::StringJudge).forEach(System.out::println);





    }
    public boolean StringJudge(String s){
        return s.startsWith("张") && s.length() == 3;
    }
}
