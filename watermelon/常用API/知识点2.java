package 常用API;

import java.util.Date;
import java.util.Random;

public class 知识点2 {
    public static void main(String[] args) {
        //要求1:打印时间原点开始一年之后的时间
        //要求2:定义任意两个Date对象,比较哪个在前哪个在后

        extracted();
        extracted1();


    }

    private static void extracted1() {
        //要求2
        Random r=new Random();
        //创建两个时间对象
        Date d=new Date(Math.abs(r.nextInt()));
        Date d1=new Date(Math.abs(r.nextInt()));
        //比较
        long time = d.getTime();
        long time1 = d1.getTime();
        if (time < time1) {
            System.out.println("time时间更早");
        }else if (time > time1){
            System.out.println("time1时间更早");
        }else {
            System.out.println("他们时间一样");
        }
    }

    //要求1
    private static void extracted() {
        //1.获取时间原点
        Date date = new Date(0);
        //2.获取date的毫秒值
        long time = date.getTime();
        //3.在这个基础上加一年的毫秒值
        long l = time + 1000L * 60 * 60 * 24 * 365;
        //4.把计算好的时间毫秒值,再设置回date中
        date.setTime(l);
        //5.打印date
        System.out.println(date);
    }
}
