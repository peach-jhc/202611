package 常用API;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class 知识点11 {
    public static void main(String[] args) {
        //ZoneDateTime:带时区的时间
        //方法调用:用类名直接调用方法
        //now() ofXxx() withXxx() minusXxx() plusXxx()

        //获取当前ZoneDateTime的时间对象
        //now()
        ZonedDateTime now = ZonedDateTime.now();
        System.out.println(now);//Asia/shanghai+现在的时间
        System.out.println("...........");
        //获取指定时间(年月日时分秒 时区)获取ZoneDateTime的对象
        //of()
        ZonedDateTime of=ZonedDateTime.of(2024,10,24,9,30,27,
                500, ZoneId.of("Asia/Shanghai"));
        System.out.println(of);//of直接获取,参数:年月日 时分秒 时区
        //ofInstant() 设置好时间轴Instant和时区对象 用ofInstant()方法传递
        Instant instant = Instant.ofEpochSecond(0);//设置时间点
        ZoneId zoneId = ZoneId.of("Asia/Shanghai");//设置shanghai时区
        ZonedDateTime time = ZonedDateTime.ofInstant(instant, zoneId);//传递
        System.out.println(time);
        System.out.println("...........");


        //修改时间系列的方法
        //withXxx()修改ZoneDateTime对象的年份 月份 日期等等
        ZonedDateTime time1 = time.withYear(2025);//修改年2025
        System.out.println(time1);
        ZonedDateTime time2 = time1.withDayOfMonth(27);//修改日期27
        System.out.println(time2);
        ZonedDateTime time3 = time2.withMonth(7);//修改月份7
        System.out.println(time3);
        System.out.println("...........");//反正看英文单词去认



        //减少时间系列的方法
        //minusXxx() 减去年份 月份 日期等等
        ZonedDateTime time4 = time3.minusYears(1);//2025减去一年
        System.out.println(time4);
        ZonedDateTime time5 = time4.minusMonths(1);
        System.out.println(time5);//减去一个月
        ZonedDateTime time6 = time5.minusDays(7);//减去七天
        System.out.println(time6);
        System.out.println("...........");
        //增加时间系列的方法
        //plusXxx()
        ZonedDateTime time7 = time6.plusDays(7);//增加了七天
        System.out.println(time7);
        ZonedDateTime time8 = time7.plusMonths(1);//增加了一月
        System.out.println(time8);
        System.out.println(time8);
        ZonedDateTime time9 = time8.plusYears(1);//增加了一年
        System.out.println(time9);
        System.out.println("...........");

        //细节:JDK8的时间对象不可变
        //如果我们修改 减少增加时间 调用者不会发生改变
        //而是产生了新的时间











    }
}
