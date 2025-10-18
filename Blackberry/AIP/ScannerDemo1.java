package AIP;

import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(StringDemo1[] args) {
        //1.创建对象
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个小数");
        //接受一个小数
        double result =sc.nextDouble();
        System.out.println(result);
    }
}
