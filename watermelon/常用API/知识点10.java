package 常用API;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class 知识点10 {
    public static void main(String[] args) {
        //Instant 时间点

        //获取当前时间对象(标准时间)
        //now()
        Instant now = Instant.now();
        System.out.println(now);
        System.out.println(".......");

        //根据(s,ms,µs)获取Instant对象(指定时间)
        //ofEpochMilli 毫秒
        Instant instant = Instant.ofEpochMilli(0l);
        System.out.println(instant);
        //ofEpochSecond 秒 一个参数秒
        Instant instant1 = Instant.ofEpochSecond(1l);
        System.out.println(instant1);
        //ofEpochSecond 秒 纳秒 2个参数秒和纳秒
        Instant instant2 = Instant.ofEpochSecond(1l,1000000000);
        System.out.println(instant2);
        System.out.println(".......");


        //指定时区
        //atZone()
        ZonedDateTime time = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println(time);
        System.out.println(".......");

        // 判断时间谁在后
        //isAfter()
        Instant instant3 = Instant.ofEpochMilli(0l);
        Instant instant4 = Instant.ofEpochMilli(01000l);
        boolean after = instant4.isAfter(instant3);
        System.out.println(after);
        // 判断时间谁在前
        //isBefore()
        Instant instant5 = Instant.ofEpochMilli(0l);
        Instant instant6 = Instant.ofEpochMilli(01000l);
        boolean before = instant5.isBefore(instant6);
        System.out.println(before);
        System.out.println(".......");


        //在Instant对象时间基础上减时间
        //minusXxx() Xxx对应不同的方法 他们的单位不一样 有s ms µs
        Instant instant7 = Instant.ofEpochMilli(0);
        Instant instant8 = instant7.minusSeconds(1);
        System.out.println(instant8);//1969-12-31 23:59:59
        System.out.println(".......");

        //在Instant对象时间基础上加时间
        //plusXxx() Xxx对应不同的方法 他们的单位不一样 有s ms µs
        Instant instant9 = Instant.ofEpochMilli(0);
        Instant instant10 = instant9.plusSeconds(1);
        System.out.println(instant10);//1970-1-1 0:0:1




    }


}
