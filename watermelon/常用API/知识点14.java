package 常用API;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

public class 知识点14 {
    public static void main(String[] args) {
        //工具类
        //period类:计算年月日(用于计算那个日期间隔)
        //Duartion类:计算秒 纳秒(用于计算两个时间精确间隔)
        //ChronoUnit类:可以计算所有时间间隔(用于计算那个日期间隔)
        //between()计算差距 后面减去前面


        //period().between 年月日
        LocalDate now = LocalDate.now();//当前时间
        LocalDate birthday = LocalDate.of(2001, 07, 27);//出生时间
        Period between = Period.between(birthday, now);//第二个参数减去第一个参数
        System.out.println("间隔" + between.getYears() + "年" + between.getMonths() + "月" + between.getDays() + "日");
        System.out.println(between.toTotalMonths());//间隔278月
        System.out.println("................");

        //Duartion().between注重于秒和纳秒
        LocalDateTime birday = LocalDateTime.of(2001, 07, 27, 0, 0, 0, 0);
        LocalDateTime now1 = LocalDateTime.now();
        Duration between1 = Duration.between(birday, now1);//后面减去前面
        System.out.println(between1);//相差203767小时54分钟16.5..秒钟
        System.out.println(between1.toDays()+"天");//to,转换成 天数
        System.out.println(between1.toMinutes()+"分钟");//转换成分钟
        System.out.println(between1.getSeconds()+"秒");//相差秒
        System.out.println(between1.toMillis()+"毫秒");
        System.out.println(between1.toNanos()+"纳秒");//相差纳秒
    }
}
