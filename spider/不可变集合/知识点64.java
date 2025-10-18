package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点64 {
    public static void main(String[] args) {
        //去重:distinct
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼","吉航程", "是一个", "大帅逼","吉航程", "是一个", "大帅逼");
        list.stream().distinct().forEach(System.out::println);

        //如果是其他JavaBean类 去重要手动重写hashcode和equals方法



    }
}
