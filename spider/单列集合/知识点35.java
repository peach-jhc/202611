package 单列集合;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class 知识点35 {
    public static void main(String[] args) {
        /*
        * 利用Set系列集合,添加字符串,且用多种方式遍历
        * 迭代器
        * for+
        * Lambda*/

        //1.创建Set集合的对象
        Set<String>set = new HashSet<>();
        //因为HashSet不重复,第一次添加返回true第二次添加返回false
        set.add("吉航程");
        set.add("是一个");
        set.add("大帅哥");
        //System.out.println(set);[是一个, 吉航程, 大帅哥]因为是无序的

        //利用迭代器遍历
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("------------------");
        //用for+循环遍历
        for (String s : set) {
            System.out.println(s);
        }System.out.println("------------------");
        //用Lambda表达式进行遍历
        set.forEach(System.out::println);




    }
}
