package 常用API;

import java.util.Date;

public class 知识点1 {
    public static void main(String[] args) {
        //JDK7前的时间相关类
        //扩展:2012前全世界时间统一标准 格林威治(英国伦敦的城市)时间(GMT)
        //地球自转一天是24h,太阳直射为中午12点(有误差)
        //2012年后原子钟(UTC)是全时间时间统一标准:铯原子震动9.1e9次为一秒钟 2k年才误差1s
        //1s=1000ms=1e6µs=1e9ns

        //Data类是JKD写好的Javabean类  用来描述时间
        //如果用空参构造创建对象 默认操作系统当前时间
        //如果用有参构造创建对象 指定时间./.


        //public Date()创建Date对象  表示当前时间
        //public Date(long date) 创建Date对象 表示指定时间
        //public void setTime(long time) 设置/修改毫秒值
        //public long getTime()   获取时间对象的毫秒值

        System.out.println("...........");
        //当前时间
        Date d = new Date();
        System.out.println(d);
        System.out.println("...........");
        //指定时间=时间原点+毫秒 1970.1.1
        Date d1 = new Date(0L);
        System.out.println(d1);
        System.out.println("...........");
        //setTime修改时间
        d1.setTime(1000L);
        System.out.println(d1);
        System.out.println("...........");
        //getTime获取当前时间的毫秒值
        long time = d1.getTime();
        System.out.println(time);
        System.out.println("...........");


    }
}
