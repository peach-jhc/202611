package 测试题;

import java.util.Scanner;

public class 测试题统计满足条件的数字 {
    public static void main(String[] args) {
        //键盘录入两个数字
        //统计这个定义域的数字 既能被三整除 又能被五整除的数字


        //分析1.键盘录入两个数字
        //2.统计这个范围里的数字
        //3.对每个数字进行判断 能不能满足

        //如果统计有多个 而不是打印
        //统计思想 弄一个==0的数 放在合适的位置++帮你数数
        int a=0;
        Scanner  scanner = new Scanner(System.in);
        System.out.println("输入一个数字表示范围的最小值");
        int n = scanner.nextInt();
        System.out.println("输入另一个数字表示范围最大值");
        int m = scanner.nextInt();
        for(int x=n;x<=m;x++){
          if(x%3==0 && x%5==0){a+=1;}



        }
        System.out.println(a);
    }
}
