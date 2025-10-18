package 测试题;

import java.util.Scanner;

public class 测试题质数 {
    public static void main(String[] args) {
        //录入一个数判断它是否为质数
        //质数:只能被1和他本身整除
        Scanner sc = new Scanner(System.in);
        System.out.println("录入一个数字吧");
        int n = sc.nextInt();
        boolean flag = true;//先假设这个结果是真
        int number=n;
        for(int i=2;i<n;i++) {
            if(number%i==0) {
                flag = false;break;
            }
        }

if(flag){
    System.out.println(number+"他是一个质数");
}else {
    System.out.println(number+"它是一个合数");
}

                }
}
