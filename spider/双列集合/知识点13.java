package 双列集合;

import java.util.Scanner;

public class 知识点13 {
    public static void main(String[] args) {
        //可变参数的练习
        //定义一个方法求和,要求灵活完成如下需求
        //:计算2+n个数的和

        //可变参数:方法形参的个数是可以变化的
        //格式:数据类型 ... 名字 例如 int ...x

        //底层:就是Java帮你创建了个数组
        System.out.println(getSUm(100000,2000000,7000000,500000000));


    }
    public static int getSUm(int...x){
        int sum = 0;
        for(int i:x){
            sum += i;
        }return sum;
    }

}
