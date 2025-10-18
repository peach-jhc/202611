import java.util.Scanner;

public class 键盘录入 {
    public static void main(String[] args) {
        //键盘录入:
        //第一套体系
        //nextInt();接受整数
        //nextdouble();接受小数

        //next();接受字符串
        //遇到空格 -t 或者回车停止接受
        /*
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数");
        int sum=sc.nextInt();//123 123
        System.out.println(sum);//123
        System.out.println("请输入二个整数");
        int num=sc.nextInt();
        System.out.println(num);//123

        Scanner sb = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String keco=sc.next();//abc bcd
        System.out.println(keco);//abc
        System.out.println("请输入二个字符串");
        String peach=sc.next();//bcd
        System.out.println(peach);
        */

        //第二套体系
        //nextline;接受字符串
        //可以接受空格制表符,遇到回车才停止接受
        Scanner ss = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String phone=ss.nextLine();//abc bac
        System.out.println(phone);//abc bac
        System.out.println("请输入二个字符串");
        String email=ss.nextLine();
        System.out.println(email);

        //建议 用第一套体系的
        //两套体系不能混用 因为你回车打打断第二套体系施法


    }

}
