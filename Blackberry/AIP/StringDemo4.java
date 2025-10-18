package AIP;

import java.util.Scanner;

public class StringDemo4 {
    public static void main(String[] args) {
        //1.假如我键盘录入一个adc
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个abc");
        String s1 = sc.next();//new出来的
        //2.代码中我定义一个adc
        String s2="abc";
        //3.用==号比较 能一样么
        System.out.println(s1==s2);//false
        //结论:
        //以后想要比较字符串里的内容,必须用字符串String里的方法
        //equals或者equalslgnoreCase方法
    }
}
