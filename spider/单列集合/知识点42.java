package 单列集合;

import java.util.TreeSet;

public class 知识点42 {
    public static void main(String[] args) {

        //TreeSet对于integer double 默认小到大
        //底层是红黑树的规则
        //对于字符,字符串类型:按照ASCLL表数字升序排序

        //如果字符串很长 比较方式按牛牛没牛比较


        xxs x1 = new xxs(2001,"jhc",23);
        xxs x2 = new xxs(07,"jhc",23);
        xxs x3 = new xxs(27,"jhc",23);
        TreeSet<xxs> set=new TreeSet<>();
        set.add(x1);
        set.add(x2);
        set.add(x3);
        //System.out.println(set);//报错,因为没指定比较规则
        //方式一:默认/自然排序 让xxs实现Comparable接口,重写抽象方法
        System.out.println(set);
        System.out.println("-----------------比较器排序-------------------------");
        //默认默认排序,满足不了,再使用比较器排序





    }
}
