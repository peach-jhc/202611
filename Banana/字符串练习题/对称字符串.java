package 字符串练习题;

import java.util.Scanner;

public class 对称字符串 {
    public static void main(String[] args) {
        //1.键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("录入一个字符串");
        String str=sc.nextLine();
        //2.反转字符串
      String result=new StringBuffer().append(str).reverse().toString();
        System.out.println(result);
        //3.比较反转和原来的是不是一样的
        if(str.equals(result)){
            System.out.println("当前字符串是对称字符串");
        }else{
            System.out.println("当前字符串不是对称字符串");
        }
        //使用Stringbuilder场景:字符串拼接 字符串反转哈哈哈哈

    }
}
