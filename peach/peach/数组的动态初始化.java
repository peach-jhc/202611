import java.util.Scanner;

public class 数组的动态初始化 {
    public static void main(String[] args) {
        //为什么要有动态初始化?
        //动态初始化:你指定数组长度 元素由系统自动分配
        //格式:数据类型[]数组名=new 数组名{数组长度}''

        //案例
        //存储五十个学生的姓名,姓名不知道,开学再说
        String[]name=new String[50];
        //自己指定长度,虚拟机给初始值
        //添加学生
        name[0]="吉航程";
        name[1]="冯国梅";
        name[2]="吉妮妮";
        //获取
        System.out.println(name[0]);
        System.out.println(name[1]);
        System.out.println(name[2]);
        System.out.println(name[3]);//我没赋值,打印的是虚拟机给的初始化的值

        //数组默认初始化类型
        //int是
        //double是0.0
        //char是'/u0000' 显示出来是空格
        //boolean是false
        //引用数据类型是null
        int[]arr=new int[100];
        System.out.println(arr[58]);//0
        System.out.println(arr[88]);//0
        System.out.println(arr[99]);//0

        //和静态的区别
        //动态初始化:手动长度 默认初始值
        //静态初始化:手动初始值 系统会根据元素个数计算数组长度

        //应用的场景:只知道元素个数,不知道存什么 用动态初始化
        //如果说明去所有数据 就用静态初始化

        //举例:使用数组 存储键盘录入的五个数字 用动态
        //把全班成绩11 12 13 录入数组 用静态



    }
}
