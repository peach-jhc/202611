package 常用API;

import java.time.*;

public class 知识点13 {
    public static void main(String[] args) {
        //Calendar类:日历类
        //LocalDate类:包含年月日
        //LocalTime类:包含时分秒 纳秒
        //LocalDateTime类:包含年月日时分秒

        //now():获取当前时间对象
        // of():获取指定时间对象
        //getXxx()获取日历中的年月日时分秒信息 如果是LocalDate类的对象去调用getXxx()方法
        //只能获得年月日 LocalTime同理
        //isBefore() isAfter()同JDK7
        //with()修改时间
        //minusXxx()减少时间
        //plusXxx()增加时间

        //LocalDateTime可以to转成其他两个对象
        ZonedDateTime time = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        System.out.println(time);
        System.out.println("..........");
        //now()获取当前时间日历对象
        LocalDate now = LocalDate.now();//当前时间日历对象
        System.out.println(now);
        System.out.println("..........");
        //of()获取指定时间日历对象
        LocalDate localDate = LocalDate.of(2001, 07, 27);//指定时间日历对象
        System.out.println(localDate);
        System.out.println("..........");

        //getXxx()获取日历对象里面的数据
        System.out.println(localDate.getYear());//获取年
        System.out.println(localDate.getMonthValue());//获取月的阿拉伯数字
        System.out.println(localDate.getDayOfMonth());//获取日
        System.out.println(localDate.getMonth());//获取月的英文
        System.out.println(localDate.getDayOfWeek());//和月一样 获取的星期的英文
        System.out.println(localDate.getDayOfWeek().getValue());//getValue变成星期的数字
        System.out.println("...................");

        //isXxx()表示判断
        //isBefor() isAfter()
        LocalDate now1 = LocalDate.now();
        LocalDate now2 = LocalDate.of(2001, 07, 27);
        boolean before = now2.isBefore(now1);
        System.out.println(before);//true
        boolean after = now1.isAfter(now2);
        System.out.println(after);//true

        //withXxx()表修改
        LocalDate localDate1 = now1.withDayOfMonth(12);//改日期
        System.out.println(localDate1);
        LocalDate localDate2 = now1.withYear(2099);//改年
        System.out.println(localDate2);
        now1.withDayOfMonth(12);//改月 我用的原来的now1改 所以年份还是没有变
        System.out.println(now1);
        //细节 一样的 改的是新增的 原来的不变诶
        System.out.println("........................");


        //minusXxx()表示减
        //now1=2024-10-24
        LocalDate localDate3 = now1.minusMonths(1);//减一月
        System.out.println(localDate3);

        //plusXxx()表示加
        //now1=2024-10-24
        LocalDate localDate4 = now1.plusMonths(1);//加一月
        System.out.println(localDate4);
        System.out.println("............................");




        //判断是否今天过生日
        LocalDate birsday = LocalDate.of(2001, 10, 24);
        LocalDate now3 = localDate.now();

        MonthDay birmd = MonthDay.of(birsday.getMonthValue(), birsday.getDayOfMonth());
        MonthDay monthDay = MonthDay.of(now3.getMonthValue(), now3.getDayOfMonth());
        if (birmd.equals(monthDay)) {
            System.out.println("吉航程祝你生日快乐!");
        }

        System.out.println("............................");


        //localTime类的方法用法一样的
        //localDateTime类的方法也一样









    }

}
