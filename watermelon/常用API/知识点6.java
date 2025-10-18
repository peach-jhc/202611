package 常用API;

import java.util.Calendar;
import java.util.Date;

public class 知识点6 {
    public static void main(String[] args) {
        //Calendar类:表示当前时间的日历对象,可以单独修改,获取时间中的年月日
        //细节:是一个抽象类 不能直接new创建它对象 通过静态方法获取子类对象

        Calendar instance = Calendar.getInstance();
        //根据系统的不同时区来获取不同的日历对象
        //细节1:会把纪元 年月日 时分秒 星期等等都放在一个数组中, 0索引纪元 1年 2月 3一年中的第几周 4一个月的第几周 5一个月的第几天 一共17个元素,默认表示当前时间
        //细节2:月份范围0-11 如果0月就是1月
        //星期:在老外眼里星期日是一个星期的第一天 星期日就是星期一 4是星期三
        // System.out.println(instance);
        //2.修改日历中的时间
        Date date = new Date(0l);
        instance.setTime(date);
        //System.out.println(instance);

        //get可以根据索引获得对应的信息 125年月日
        //Java在Calendar类中,把索引对于的都定义了常量 找Calendar源码也行
        int year = instance.get(1);
        int month = instance.get(2);
        int day = instance.get(5);
        int week = instance.get(Calendar.DAY_OF_WEEK);
        System.out.println(year+"年"+month+"月"+day+"日"+getWeek(week));


        //set方法
        instance.set(Calendar.YEAR,2001);


    }
    //传入对应数字1-7我返回对应的星期
    //查表法
    public static String getWeek(int week) {
        //定义一个数组 让数字和星期几产生关联
        String[]arr={"","星期日","星期一","星期二","星期三","星期四","星期五","星期六"};
        //根据索引返回对应的星期
        return arr[week];
    }
}
