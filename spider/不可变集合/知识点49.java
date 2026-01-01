package 不可变集合;

import java.util.Iterator;
import java.util.List;

public class 知识点49 {
    public static void main(String[] args) {
        //不可变集合: 长度不可变 内容不可变
        //如果你创建了个集合 只希望 别人查询 不希望别人增删改 那你可以创增删改查


        //不可变List集合 只能查询 不能增删改
        List<String> list = List.of("吉航程", "冯国梅", "吉妮妮");
        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println("..........................");
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("..........................");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("..........................");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println("..........................");
        for (int i = 0; i < 100; i++) {
            System.out.println("1");
        }
    }}
