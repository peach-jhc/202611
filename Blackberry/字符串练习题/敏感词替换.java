package 字符串练习题;

import java.util.Scanner;

public class 敏感词替换 {
    public static void main(String[] args) {
        //String replace(旧,新)替换
        //一样的不改变原来字符串 要去接受才能获取
        /*
        String xxx="我操你妈逼 你妈死了";
        String lll=xxx.replace("我操你妈逼 你妈死","********");
        System.out.println(lll);
        */

        Scanner sc = new Scanner(System.in);
        System.out.println("请发布友好的评论");

        //写一个敏感词库
        String[]arr={"你妈","死","我操","母狗","鸡巴","精子"};
        String n = sc.nextLine();
        for (int i = 0; i < arr.length; i++) {
            //循环得到每个敏感词,依次替换

             n=n.replace(arr[i],"***");

        }System.out.println(n);
    }
}
