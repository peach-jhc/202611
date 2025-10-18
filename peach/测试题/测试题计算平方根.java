package 测试题;

import java.util.Scanner;

public class 测试题计算平方根 {
    public static void main(String[] args) {
        //键盘录入一个>=2的数 计算且返回x的平方根 结果只保留整数 小数舍去

        //思路
        //10
        //1*1=1
        //2*2=4
        //3/3=9
        //4*4=16 16>10
        //推断10的平方根介于3-4之间

        //在代码中
        //从1开始循环 拿着数字的平方和录入数字对比
        //如果相等 那么这么数就是他的平方根个
        //如果大于 那么这个数字的前一个数字就是录入数字的平方根


         //代码实现
        Scanner  scanner = new Scanner(System.in);
        System.out.println("录入一个数字吧");
        int n = scanner.nextInt();
        int number=n;
        for(int i=1;i<=number;i++){
            if(i*i==number){
                System.out.println(i+"是m的算术平方根");
            break;}else if(i*i>number){
                System.out.println((i-1)+"是m算数平方根的整数部分");break;
            }
        }







    }
}
