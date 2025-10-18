package 测试题;

import java.util.Scanner;

public class 测试题用户选择 {
    public static void main(String[] args) {
        //1查机票 2订机票 3改机票 4或者其他退出
        Scanner  scanner = new Scanner(System.in);
        System.out.println("选择您要咨询的业务");
        int n = scanner.nextInt();
        switch(n){
            case 1:
                System.out.println("正在为您查询机票");
                break;
            case 2:
                System.out.println("正在为您预定机票");
                break;
            case 3:
                System.out.println("正在为您改签机票");
                break;
            case 4:
                System.out.println("正在为您退出");
                break;
            default:
                System.out.println("正在为您退出");
                break;
        }
    }
}
