package 测试题;

import java.util.Scanner;

public class 测试题求各位的数 {
    public static void main(String[] args) {
        //键盘录入一个三位数,获取其中的个位 十位 百位
        //1.键盘录入
        //导包(自动)
        Scanner SC=new Scanner(System.in);
        System.out.println("please enter a number");
        int number =SC.nextInt();
        //获取个位 十位 百位
        //个位 数字%10
        //十位 数字/10%10
        //百位 数字/100%10
        int ge=number%10;
        int shi=number/10%10;
        int bai=number/100%10;
        int qian =number/1000%10;
        //输出 个十百
        System.out.println("Ge: " + ge);
        System.out.println("Shi: " + shi);
        System.out.println("Bai: " + bai);;
        System.out.println("qian: " + qian);;

    }
}
