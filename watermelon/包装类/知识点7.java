package 包装类;

import java.util.Scanner;

public class 知识点7 {
    public static void main(String[] args) {
        //定义一个方法实现toBinaryString方法的效果
        //要求:将一个十进制的整数转成字符串表示的二进制的数

        //除基取余法:不断的除以基数,(几进制 就除几)得到余数
        //直到商为0,再将余数倒着拼接起来就行
        System.out.println("请输入一个正整数");
        Scanner sc = new Scanner(System.in);
        int i= sc.nextInt();
        System.out.println("自己写的方法"+toBinaryString(i));
        System.out.println("Java的toBrinaryString方法"+Integer.toBinaryString(i));

    }
    public static String toBinaryString(int n) {
        //方法核心:不断除以2直到商为0,将余数倒着拼接成字符串
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (n==0) {
                break;
            }
            //先取余数再除2
            int i = n % 2;
            sb.insert(0, i);
            n = n / 2;
        }return sb.toString();




    }
}
