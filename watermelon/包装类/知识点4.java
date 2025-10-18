package 包装类;

import java.util.Scanner;

public class 知识点4 {
    public static void main(String[] args) {
        //键盘录入

        /*Scanner s=new Scanner(System.in);
        System.out.println("请输入yige字符串");
        String i = s.next();
        System.out.println(i);*/

        //弊端:当我们再使用next,nextint,nextdouble
        //在接收数据的时候,遇到空格 回车 制表符就停止了
        //如果录入123 123 那么此时就只能接受123
        //我想要123 123
        //约定:以后我们录入数据我们统一使用
        //nextline()方法 这样遇到 制表符 空格就不停止了
        //特点:遇到回车才停止
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入");
        String string = sc.nextLine();
        System.out.println(string);
        //得到的是字符串 如果你想计算 那么就用类型转换就行了
        int i = Integer.parseInt(string);
        i=i*10;
        System.out.println(i);


    }
}
