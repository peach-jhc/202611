package 包装类;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Scanner;

public class 知识点9 {
    public static void main(String[] args) {
        //判断任意一个年份是闰年还是平年
        //要求用JDK7 和 JDK8两种方式计算
        //闰年:二月有29天||一年有366天

        //JDK7
        //思路:可以用毫秒值计算是不是365天的毫秒值 但是太麻烦
        //用日历 设置X年的3.1日 然后往前减一天 看是29还是28
        //或者设X+1年的1月1日 往前减一天看是一年中的第几天 是365还是366


    }

    private static void JDK8no2() {
        //用天数算的这一次是 JDK8day_of_year算的
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要判断的年份 例2001");
        int year = sc.nextInt();
        LocalDate localDate = LocalDate.of(year+1, 1, 1);
        LocalDate localDate1 = localDate.minusDays(1);
        int dayOfYear = localDate1.getDayOfYear();
        if(dayOfYear==365){
            System.out.println(year+"年是平年");
        }else{
            System.out.println(year+"是闰年");
        }
    }

    private static void JDK8no1() {
        //一样的 用日历 JDK8day_of_month算的
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要判断的年份 例2001");
        int year = sc.nextInt();
        LocalDate localDate = LocalDate.of(year, 3, 1);
        LocalDate localDate1 = localDate.minusDays(1);
        int dayOfMonth = localDate1.getDayOfMonth();
        if(dayOfMonth==28){
            System.out.println(year+"是平年");
        }else{
            System.out.println(year+"是闰年");
        }

    }

    private static void JKD7no2() {
        //或者设X+1年的1月1日 往前减一天看是一年中的第几天 是365还是366
        //JDK7day_of_year算的
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要判断的年份 例2001");
        int year = sc.nextInt();
        Calendar instance = Calendar.getInstance();
        instance.set(year+1,0,1);
        instance.add(Calendar.DAY_OF_MONTH,-1);
        int day = instance.get(Calendar.DAY_OF_YEAR);
        if(day==365){
            System.out.println(year+"年是平年");
        }else{
            System.out.println(year+"是闰年");
        }


    }

    private static void JKD7no1() {
        //用日历 设置X年的3.1日 然后往前减一天 看是29还是28
        //JDK7day_of_month算的
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您要判断的年份");
        int x = sc.nextInt();
        Calendar c = Calendar.getInstance();
        c.set(x,2,1);
        c.add(Calendar.DAY_OF_MONTH,-1);
        int i = c.get(Calendar.DAY_OF_MONTH);
        System.out.println(i);
        if(i==28){
            System.out.println(x+"是平年");
        }else{
            System.out.println(x+"是闰年");
        }
    }
}
