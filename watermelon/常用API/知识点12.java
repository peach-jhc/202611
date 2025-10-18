package 常用API;

import java.awt.desktop.OpenFilesEvent;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class 知识点12 {
    public static void main(String[] args) {
        //DateTimeFormatter类:用于时间的格式化或者解析
        //ofPattern():静态 类名点创建 获得格式对象 返回的是一个 DateTimeFormatter 对象
        //format():返回字符串

        ZonedDateTime zonedDateTime = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss EE a");
        String format = zonedDateTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss EE"));
        System.out.println(format);

        ZonedDateTime zonedDateTime1 = Instant.now().atZone(ZoneId.of("Asia/Shanghai"));
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss EE");
        System.out.println(dateTimeFormatter.format(zonedDateTime1));


        //DateTimeFormatter类是用于时间的格式化或者解析的,可以和JDK7
        //时间的SimpDateForat类差不多,我用了链式编程 我先定义了现在的时间,然后设置了时区
        //用ofPattern()方法设置了时间格式得到了DateTimeFormattern对象
        //我用我设置的时间对象去调用format()方法 然后我把设置好的格式传递进去 最后获得了字符串format且打印


    }
}
