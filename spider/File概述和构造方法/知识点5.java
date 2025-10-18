package File概述和构造方法;

import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class 知识点5 {
    public static void main(String[] args) {
        /*
        *
        *getName():返回文件的名称(带后缀)
        *lastModified():返回文件最后的修改时间(时间毫秒值)
        * */

        //getName():返回文件的名称(带后缀)或者文件夹名字
        File file1=new File("C:\\Users\\13296\\Desktop\\exo\\a.txt");
        String name = file1.getName();//返回文件的名称(带后缀)
        System.out.println(name);

        File file2=new File("C:\\Users\\13296\\Desktop\\exo");
        String name1 = file2.getName();//返回文件夹的名字
        System.out.println(name1);

        System.out.println("===============");

        //lastModified():返回文件最后的修改时间(时间毫秒值)
        File file3=new File("C:\\Users\\13296\\Desktop\\exo\\a.txt");
        long l = file3.lastModified();//返回最后修改时间的毫秒值
        LocalDateTime dateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(l), ZoneId.systemDefault());

        // 创建 DateTimeFormatter 并定义格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH时mm分ss秒");

        // 格式化 LocalDateTime 为字符串
        String formattedDate = dateTime.format(formatter);

        // 输出结果
        System.out.println(formattedDate);


    }
}
