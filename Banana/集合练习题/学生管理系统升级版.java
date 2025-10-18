package 集合练习题;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class 学生管理系统升级版 {
    public static void main(String[] args) {
        //要求:为学生管理系统书写一个登录 注册 忘记密码的功能
        //只有用户登陆成功之后才能进到学生管理系统进行增删改查
        //登陆界面
        /*
        sout("欢迎来到学生管理系统")
        sout("请选择操作 1.登陆 2.注册 3.忘记密码")
        */
        //用户类 密码 身份证号码 手机号码
        /*注册功能需要满足:
         */
  /*登录功能
  1.键盘录入用户名
  2.键盘录入密码
  3.键盘录入验证码
  验证码要求:用户如果未注册 直接结束方法
  且提示:用户名未注册 请先注册
  判断验证码是否正确  如果不正确 重新输入
  在判断用户名和密码是否正确 有3次机会
  验证码规则:长度5 由4为大写或者小写字母组成可以重复
  和1位数字组成 且数字可以在任何位置
   */
 /*修改密码
 1.键盘录入用户名 判断用户名是否存在 如果不存在
 直接姐夫方法 且提示:未注册
 2.键盘录入身份证和手机号
 3.判断当前的手机号和身份证是否一致
 如果一直,则提示输入新密码进行修改
 如果不一致 则提示:账号信息不匹配 修改失败
  */
        ArrayList<users> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("欢迎来到学生管理系统");
        System.out.println("请选择操作:1.登录 2.注册 3.修改密码");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.println("登陆的方法");
            case 2:
                zhuche();
            case 3:
                System.out.println("修改密码的方法");
            default:
                System.out.println("没有这个选项");

        }


    }

    //注册的方法
    public static void zhuche() {
        ArrayList<users> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("请注册未使用过的用户名");
        System.out.println("要求长度3~15之间");
        System.out.println("字母和数字组合且不能为纯数字");
        String username = scanner.nextLine();


        if (username.length() < 3 && username.length() > 15) {
            System.out.println("用户名长度应该在3~15之间,请按要求输入用户名");
        }

        while (true) {
            int check = check(list, username);
            int length = username.length();
            if (check == -1) {
                System.out.println("该用户名尚未注册可以使用");
                break;
            } else {
                System.out.println("改用户名已有用户使用,请重输入");
                break;
            }
        }
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (c >= 48 && c <= 57) {
            } else {
                System.out.println("请保证用户名数字字符在0~9之间,请重输入");
                break;
            }
            if (c >= 97 && c <= 122) {
            } else {
                System.out.println("请按要求输入字符串1,请重输入");
                break;
            }
            if (c >= 65 && c <= 90) {
            } else {
                System.out.println("请按要求输入字符串2,请重输入");
                break;
            }
        }
        int count = 0;
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (c >= 48 && c <= 57 || c >= 65 && c <= 90) {
                count = count + 1;
            }
        }
        if (count > 0) {
            System.out.println("用户名注册成功");
        } else {
            System.out.println("用户名至少包含一个字母,请重输入");
        }
    }

    //注册方法内: 检查username唯一性
    public static int check(ArrayList<users> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }

    //注册方法内:检查username字符规范性
    public static boolean check1(String username) {
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (c >= 48 && c <= 57) {
            } else {
                System.out.println("请保证用户名数字字符在0~9之间,请重输入");
                return false;
            }
            if (c >= 97 && c <= 122) {
            } else {
                System.out.println("请按要求输入字符串,请重输入");
                return false;
            }
            if (c >= 65 && c <= 90) {
            } else {
                System.out.println("请按要求输入字符串,请重输入");
                return false;
            }
        }
        return true;
    }
}
