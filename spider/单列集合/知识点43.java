package 单列集合;

import java.util.TreeSet;

public class 知识点43 {
    public static void main(String[] args) {
        System.out.println("-----------------比较器排序-------------------------");
        //默认默认排序,满足不了,再使用比较器排序
        /*
        存入四个字符串c,ab,df,qwer
        比较规则:按长度排序,一样的按首字母
        * */

        TreeSet<String> set=new TreeSet<>();
        set.add("c");
        set.add("ab");
        set.add("df");
        set.add("qwer");
        System.out.println(set);//默认[ab, c, df, qwer]
        //不能满足 采用比较器排序comparator
        TreeSet<String> set1=new TreeSet<>(( o1,  o2)-> {
                //o1:当前要添加的元素
                //o2:已经在红黑树中存在的元素
                //返回值规则之前一样

                /*我的要求:
                  1.按照字符串长度
                  2.如果一样,按照牛牛比较方式排序
                * */
                int i = o1.length() - o2.length();
                return i==0?o1.compareTo(o2):i;

        });
        set1.add("c");
        set1.add("ab");
        set1.add("df");
        set1.add("qwer");

    }
}
