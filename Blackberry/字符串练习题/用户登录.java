package 字符串练习题;

import java.util.Scanner;

public class 用户登录 {
    public static void main(String[] args) {
        //已知用户名和密码 请用程序实现模拟用户登录
        //总共有三次机会 登录之后给出相关提示

        //读题拆解法:
        //1.定义两个变量记录正确的用户名和密码
        String rightUserName="15775974957";
        String rightPassword="99jhcfgm";
        for (int i = 0; i < 3; i++) {
            //2.键盘录入模拟输入用户名和密码
            Scanner sc=new Scanner(System.in);
            System.out.println("请输入用户名");
            String UserName=sc.next();
            System.out.println("请输入您密码");
            String Password=sc.next();
            //3.比较
            if(UserName.equals(rightUserName) && Password.equals(rightPassword)){
                System.out.println("用户登录成功");break;
            }else{
                if(i==2){//最后一次输入也错误 提示账号被锁定
                    System.out.println("您的账户已被锁,请联系管理员");
                     }else{System.out.println("登录失败,请检查用户名或密码,您还剩余"+(2-i)+"次机会输入");}

            }
        }
    }
}
