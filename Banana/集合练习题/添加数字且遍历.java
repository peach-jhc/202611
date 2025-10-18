package 集合练习题;

import java.util.ArrayList;

public class 添加数字且遍历 {
    public static void main(String[] args) {
        //定义一个集合添加数字且遍历
        //包装类 bute变Bute  ....其他都一样的变法的
        //除了 char变Character 和int变Integer
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        //遍历集合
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
