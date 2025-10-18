package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点63 {
    public static void main(String[] args) {
        System.out.println("------过滤-------");
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼");
        //获取前几个元素  和索引没关系
        list.stream().limit(4).forEach(System.out::println);
        System.out.println("-----------");
        //跳过前几个元素
        list.stream().skip(2).forEach(System.out::println);
    }
}
