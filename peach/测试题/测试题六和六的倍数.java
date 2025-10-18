package 测试题;

import java.util.Scanner;
//用三元运算符比较老虎体重
public class 测试题六和六的倍数 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入公虎体重");
        int a = sc.nextInt();
        System.out.println("请输入母虎体重");
        int b = sc.nextInt();
        //用boolean c = (a == b);只能看见true和false
        //我想看见yes or no 就用三元运算符 三元运算符里面记的要打引号哦
        String s =a==b?"yes":"no";
        System.out.println(a==b?"yes":"no");





    }
}
