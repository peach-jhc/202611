package 不可变集合;

import java.util.ArrayList;

public class 知识点55 {
    public static void main(String[] args) {
        //创建一个集合 存储字符串
        //把吉开头的存入一个新集合中
        //把吉开头 且长度为9的存入另一个新集合中

        ArrayList<String> list = new ArrayList<String>();
        list.add("吉航程");
        list.add("吉航程是");
        list.add("吉航程是一个");
        list.add("吉航程是一个大");
        list.add("吉航程是一个大帅逼");
        ArrayList<String> list1 = new ArrayList<String>();
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).startsWith("吉")){
                list1.add(list.get(i));
            }
        }
        ArrayList<String> list2 = new ArrayList<String>();
        for (int i = 0; i < list1.size(); i++) {
            if(list1.get(i).length()==9){
                list2.add(list1.get(i));
            }
        }
        for (int i = 0; i < list2.size(); i++) {
            System.out.println(list2.get(i));
        }
        //老方法写 麻烦不

        //新方法 Stream流

        list.stream().filter(name->name.startsWith("吉")).filter(name->name.length()==9).forEach(System.out::println);
    }
}
