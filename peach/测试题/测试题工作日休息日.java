package 测试题;

import java.util.Scanner;

public class 测试题工作日休息日 {
    public static void main(String[] args) {
        //1-5工作 67休息
        //分析
        //1. 键盘录入星期几
        //2.用if else写对应星期应该工作还是休息


        /*Scanner sc = new Scanner(System.in);
        System.out.println("今天周几啊");
        int n = sc.nextInt();
        //n应该在1-7
        if(n>0&&n<=7){if (n <= 5) {
            System.out.println("今天工作日");
        } else {
            System.out.println("今天休息日");
        }}*/


        System.out.println("............................................................");


        /*Scanner in = new Scanner(System.in);
        System.out.println("今天周几啊");
        int n = in.nextInt();
        switch (n){
            case 1 -> System.out.println("今天工作日");
            case 2-> System.out.println("今天工作日");
            case 3-> System.out.println("今天工作日");
            case 4-> System.out.println("今天工作日");
            case 5-> System.out.println("今天工作日");
            case 6-> System.out.println("今天休息日");
            case 7-> System.out.println("今天休息日");
            default -> System.out.println("请重新输入"); }*/
        //因为1-5结果一样 6-7结果一样 可以用case穿透

        /*Scanner in = new Scanner(System.in);
        System.out.println("今天周几啊");
        int n = in.nextInt();
        switch(n){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("今天工作日");
                break;
            case 6:
            case 7:
                System.out.println("今天休息日");
                break;
                default:System.out.println("请重新输入");
                break，}*/
        //用了case穿透 第一个case后面可以跟多个要匹配的值


       /* Scanner in = new Scanner(System.in);
        System.out.println("今天周几啊");
        int n = in.nextInt();
        switch(n){
            case 1,2,3,4,5: System.out.println("今天工作日");
                break;
            case 6,7: System.out.println("今天休息日");
                break;
        default:
        System.out.println("请重新输入");
        break;}*/


        //用JDK12新特性继续简化
        Scanner in = new Scanner(System.in);
        System.out.println("今天周几啊");
        int n = in.nextInt();
        switch (n) {
            case 1, 2, 3, 4, 5 -> System.out.println("今天工作日");
            case 6, 7 -> System.out.println("今天休息日");
            default -> System.out.println("请重新输入");
        }
        //最简写法

    }
}