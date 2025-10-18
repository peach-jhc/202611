package 测试题;

import java.util.Scanner;

public class 测试题运动计划 {
    public static void main(String[] args) {
        //周一跑步 周二游泳 周三散步 周四动感单车 周五拳击 周六爬山 周日好好的吃一顿把吧
        //分析1.键盘录入星期
        //用switch匹配星期几 对应的该干什么
        Scanner sc = new Scanner(System.in);
        System.out.println("今天星期几");
        int day = sc.nextInt();
        switch(day){
            case 1:
                System.out.println("跑步");
                break;
            case 2:
                System.out.println("游泳");
            break;
            case 3:
                System.out.println("散步");
            break;
            case 4:
                System.out.println("动感单车");
            break;
            case 5:
                System.out.println("拳击");
            break;
            case 6:
                System.out.println("爬山");
            break;
            case 7:
                System.out.println("吃一顿");
            break;
            default:
                System.out.println("乱求说");
                break;


        }
    }
}
