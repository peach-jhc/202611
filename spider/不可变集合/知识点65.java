package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Stream;

public class 知识点65 {
    public static void main(String[] args) {
        //合并:尽量保证两个流的数据类型是一样的
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "吉航程", "是一个", "大帅逼");

        ArrayList<String> list1 = new ArrayList<>();
        Collections.addAll(list1, "吉航程", "是一个", "大富翁");


        Stream.concat(list.stream(), list1.stream()).forEach(System.out::println);


    }
}
