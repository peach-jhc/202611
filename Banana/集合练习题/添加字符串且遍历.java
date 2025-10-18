package 集合练习题;

import java.util.ArrayList;

public class 添加字符串且遍历 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<String> list=new ArrayList<>();
        //添加元素
        list.add("我操你妈");
        list.add("你妈那批");
        list.add("死妈杂种");
        //遍历
        System.out.print("{");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                System.out.print(list.get(i));
            }else{
                System.out.print(list.get(i)+",");
            }

        }System.out.print("}");

    }

}
