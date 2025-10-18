package 不可变集合;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringJoiner;

public class 知识点92 {
    public static void main(String[] args) {
        /*
        * 要求:创建集合添加学生对象 属性:name age
        * 把姓名和年纪拼接成:吉航程,23这样的字符串
        * 且放入数组里面(必须使用方法引用)
        * */
        uu u1 = new uu("吉航程",23);
        uu u2 = new uu("冯国梅",23);
        ArrayList<uu> list=new ArrayList<>();
        list.add(u1);
        list.add(u2);

        String[] array = list.stream().map(new 知识点92()::method).toArray(String[]::new);
        System.out.println(Arrays.toString(array));


    }
    public String method(uu x){
        StringJoiner sj=new StringJoiner(",");
        StringJoiner add = sj.add(x.getName()).add(String.valueOf(x.getAge()));
        return sj.toString();

    }

}
