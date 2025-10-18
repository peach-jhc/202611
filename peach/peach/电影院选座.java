import java.util.Scanner;

public class 电影院选座 {
    //电影院卖了100张票 序列为1-100
    //奇数坐左边 反之

    //分析
    //1.键盘录入票序列
    //ifelse判断是奇数还是偶数 决定坐左边还是右边
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请问您的票序列好多");
        int b = sc.nextInt();
        //只有当票序列在1-100才是真实有效的电影票
        if(b>=1&&b<=100){if (b%2==0){System.out.println("right");}
        else{System.out.println("left");}}
        //这也叫if的嵌套



    }}

