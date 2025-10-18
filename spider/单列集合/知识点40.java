package 单列集合;

import java.util.LinkedHashSet;

public class 知识点40 {
    public static void main(String[] args) {
        //LinkedHashSet:有序 不重复 无索引
        //它是HashSet的儿 但是它有序
        //底层依然是哈希表,但是每个元素多了一个双链表机制记录存储的顺序
        xxs x1 = new xxs(1,"吉航程",23);
        xxs x2 = new xxs(27,"吉航程",23);
        xxs x3 = new xxs(727,"吉航程",23);

        LinkedHashSet set = new LinkedHashSet();
        set.add(x1);
        set.add(x2);
        set.add(x3);
        System.out.println("有序");
        System.out.println(set);

        //总结:如果要求数据去重 默认选择HashSet
        //如果又要去重又要有序  默认选择LinkedHashSet
    }
}
