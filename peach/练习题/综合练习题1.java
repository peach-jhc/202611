package 练习题;

import java.util.Scanner;

public class 综合练习题1 {
    public static void main(String[] args) {
        //需求:机票价格按照淡季旺季,头等舱经济舱收费的,输入机票原价,月份,头等舱或者经济舱
        //按照规则打折:旺季5-10月头等舱9折,经济舱85折,淡季11-来年4月,头等舱7折,经济舱65折
        Scanner sc = new Scanner(System.in);
        System.out.println("输入您购买的月份");
        int n = sc.nextInt();
        System.out.println("输入您购买的机型 0表示头等舱 1表示经济舱");
        int m=sc.nextInt();
        System.out.println("输入您购买的原价");
        double p=sc.nextDouble();

             double price3=method(n,m,p);
             System.out.println("您的机票折后"+price3+"美金");
    }
    //我要干嘛? 算机票折后价格
    //我需要什么? 我需要月份 原价 经济舱还是头等舱
    //最后的值需要返回吗? 需要
    public static double method(int yue,int X,double price) {
        double price2=price;

        if (yue >= 5 && yue <= 10 && X == 1) {
          price2 = price * 0.85;
            return price2;

        } else if (yue >= 5 && yue <= 10 && X == 0) {
            price2 = price * 0.90;
            return price2;

        }else if(yue >5 ||yue==11||yue==12&&X==1){
            price2 = price * 0.65;
            return price2;
        }else if(yue >5 ||yue==11||yue==12&&X==0){
             price2 = price * 0.70;

        }
        return price2;
    }//自己写的,缺点就是如果乱输入没有其他的提示了,只能保证在输入正确的情况运算结果才对 可以改进

}
