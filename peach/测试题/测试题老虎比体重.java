package 测试题;

import java.util.Scanner;
//输出6或者6的倍数
public class 测试题老虎比体重 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int b= sc.nextInt();
        System.out.println("enter a number");
        int a = sc.nextInt();
        boolean s= a==6||b==6||(a+b)%6==0;
        System.out.println(s);

    }
}
