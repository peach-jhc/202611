package 常用API;

import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

public class 知识点9 {
    public static void main(String[] args) {
        //JDK8新增的时间相关类
        //JDK8增加了很多方法 保证了多线程方法
        //Zoneid时区类 用类名点就可以调用了



        // 获取Java定义的所有时区 大约600个
        //availabZoneIds()
        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(availableZoneIds);//Asia/shanghai
        System.out.println("..........");


        //获取当前系统的默认时区
        //systemDefault()
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println(zoneId);
        System.out.println("..........");


        //获取指定的时区
        //of()
        ZoneId zoneId1 = ZoneId.of("America/Belize");
        System.out.println(zoneId1);


    }
}
