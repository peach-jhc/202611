import java.sql.SQLOutput;
import java.util.Scanner;

public class 力扣算法题 {
    public static void main(String[] args) {
        //输入两个int范围的数
        //不使用*/%得到商和余数
          //分析:键盘录入两个数
        //用while循环 和减法做
        int x=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个数字作为除数");
        int n = sc.nextInt();
        System.out.println("输入另一个数字作为被输出");
        int m = sc.nextInt();
        while(n>=m){
            n=n-m;
            x+=1;
        };
        System.out.println("n/m的"+"商为"+x);
        System.out.println("余"+n);


    }
}
