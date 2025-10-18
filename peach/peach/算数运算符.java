import java.util.Scanner;

public class 算数运算符 {
    public static void main(String[] args) {
        //     /
        System.out.println(10/2);//5
        //整数参与计算只能得到整数的
        System.out.println(10/3);//3
        //有小数才能有小数（有可能不精确的）
        System.out.println(10.0/3);//3.3333333333333333333335
        //如果需要精确需要用后面知识
        System.out.println(10%3);//1
        // %
        System.out.println(10%3);//1
        System.out.println(10%5);//0
        System.out.println(10%9);//1
        //应用场景：可以用取模判断A是否可以整除B
        //A%B 10%3
        //可以判断A是否为偶数
        //A%2 如果结果0那么是偶数 反之
        //斗地主发牌 三个玩家，把每张牌把每张牌都定义为一个序号
        //拿着序号%3
        //如果结果为1就发给第一个玩家
        //如果结果为2就发给第二个玩家
        //如果结果为0就发给第三个玩家

        System.out.println("....................................");



        //键盘录入一个三位数,获取其中的个位 十位 百位
        //1.键盘录入
        //导包(自动)
        Scanner SC=new Scanner(System.in);
        System.out.println("please enter a number");
        int number =SC.nextInt();
        //获取个位 十位 百位
        //个位 数字%10
        //十位 数字/10%10
        //百位 数字/100%10
        int ge=number%10;
        int shi=number/10%10;
        int bai=number/100%10;
        int qian =number/1000%10;
        //输出 个十百
        System.out.println("个位是: " + ge);
        System.out.println("十位是: " + shi);
        System.out.println("百位是: " + bai);;
        System.out.println("千位是: " + qian);

        System.out.println("....................................");
        byte b1=101;
        byte b2=100;
        //大强制转成小可能出错
        byte result=(byte) (b1+b2);
        System.out.println(result);
        // +的操作 只要有字符串参与都是拼接操作
        //多个字符串 参与 从左到右 依次拼
        System.out.println(2000+1+"吉航程");//2001吉航程
        System.out.println("JHC "+100+"LOL");//JHC100LOL
        System.out.println("ABC"+true);//ABCtrue
        System.out.println('吉'+"航程"+07);//吉航程07
        System.out.println("....................................");
        //看清楚字符串和变量
        int age  = 22;
        System.out.println("jhc" + age + "years");//jhc 18 years
        System.out.println("jhc" + "age" + "years");//jhcageyears
        /*连续加从左到右依次计算 1+2=3 3和"abc" 前面是字符串"3abc"
        再用字符串"3abc"和2做拼接 答案"3abc"2
        再用"3abc"2和1做拼接 答案是"3abc"+21*/
        System.out.println(1+2+"abc+"+2+1);//3abc+21
        System.out.println("....................................");
        //char+数字 会把字符通过ASCll表查询对应的数字在相加
        char a='a';//a的ASCll表对应的数字是97
        int result1=a+727;//97+727
        System.out.println(result1);//824
        //char+字符  拼接操作
        char b='吉';
        String q="航程";
        System.out.println(b+q);

        System.out.println("....................................");
        //++和--自己写一行不参与计算,写前面和后面是一样的结果都是+-1
        int x=1;
        x++;//x自增1
        System.out.println(x);//2
        int peach =61;
        peach--;//peach自减1
        System.out.println(peach);//60
        int baby=92;
        --baby;
        System.out.println(baby);//91
        int mm=100;
        ++mm;
        System.out.println(mm);//in99 101
        //看Test3了

    }
}