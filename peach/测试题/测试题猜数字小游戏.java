package 测试题;

import java.util.Random;
import java.util.Scanner;

public class 测试题猜数字小游戏 {
    public static void main(String[] args) {
        //随机生成1-100随机数
        //猜测它是好多
        //判断两个数字给出提示
        //大了 小了 猜中了

        //注意事项 int umber=rand.nextInt(100)+1;不能写在循环里面
        //不然他每次都要重新生成随机数的
        int count=0;
        Random rand = new Random();
        int umber=rand.nextInt(100)+1;
        Scanner sc = new Scanner(System.in);
        System.out.println(umber);
while(true){
    System.out.println("请输入你要猜的数字");

    int guessss = sc.nextInt();
    count++;
    if(count==3){
        System.out.println("猜中了");break;
    }
    if(guessss>umber){
        System.out.println("猜大了哦");
    }else if(guessss<umber){
        System.out.println("猜小了哦");}
    else{
        System.out.println("猜中了");break;}


        }
    }
}