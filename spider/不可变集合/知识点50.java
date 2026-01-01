package 不可变集合;

import java.util.Iterator;
import java.util.Set;

public class 知识点50 {
    public static void main(String[] args) {
        //不可变Set集合
        //细节:当我们要获取一个不变的Set集合时,里面的参数要保持唯一性
        Set<String> set = Set.of("吉航程", "冯国梅", "吉妮妮");
        for (String s : set) {
            System.out.println(s);
        }
        System.out.println("..........................");
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        for (int i = 0; i < 1000; i++) {
            System.out.println("3");
        }
    }
}
