package 常用API;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class 知识点15 {
    public static void main(String[] args) {
        //ChronoUnit类:可以计算所有时间间隔(用于计算那个日期间隔)
        //come on 傻逼API

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime brithday = LocalDateTime.of(2001, 07, 27, 0, 0, 0, 0);
        System.out.println(ChronoUnit.YEARS.between(brithday, now));//年
        System.out.println(ChronoUnit.MONTHS.between(brithday, now));//月
        System.out.println(ChronoUnit.DAYS.between(brithday, now));//日
        System.out.println(ChronoUnit.HOURS.between(brithday, now));//时
        System.out.println(ChronoUnit.MINUTES.between(brithday, now));//分
        System.out.println(ChronoUnit.SECONDS.between(brithday, now));//秒
        System.out.println(ChronoUnit.MILLIS.between(brithday, now));//毫秒
        System.out.println(ChronoUnit.MICROS.between(brithday, now));//微秒
        System.out.println(ChronoUnit.NANOS.between(brithday, now));//纳秒
        System.out.println(ChronoUnit.HALF_DAYS.between(brithday, now));//半天
        System.out.println(ChronoUnit.DECADES.between(brithday, now));//十年数
        System.out.println(ChronoUnit.CENTURIES.between(brithday, now));//百年(世纪)
        System.out.println(ChronoUnit.MILLENNIA.between(brithday, now));//千年
        System.out.println(ChronoUnit.ERAS.between(brithday, now));//纪元




    }
}
