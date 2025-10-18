package 常用API;

import java.util.Calendar;
import java.util.Date;

public class 知识点8 {
    public static void main(String[] args) {
        //Calendar类中的add()方法
        //对日期:正数加,负数减.
        Date d = new Date(0);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(d);
        System.out.println(calendar.get(Calendar.YEAR));//1970
        calendar.add(Calendar.YEAR, 55);
        System.out.println(calendar.get(Calendar.YEAR));//2025
        System.out.println("...................................");
        //Calendar类中的getTime()方法
        Calendar calendar1 = Calendar.getInstance(); // 初始化时，获取系统当前时间
        Date date = calendar1.getTime(); // 将当前时间以 Date 对象返回

        System.out.println(date); // 输出当前时间

        /*
        * Calendar类就是一个日历
        * 他是抽象类 不能new 只能用静态方法Calendar.getIntance获取
        * set()设置日历中的参数 get()获取日历中的参数
        * setTime()传递日期给日历 getTime()获取日历的日期 前者把日期传递变日历 后者把日历变日期 一个是返回Calendar对象 一个是Date对象
        * add()是在原来的日历上 改变参数 正加负数减
        * */




















        }
}
