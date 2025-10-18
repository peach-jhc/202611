package IO流;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class 知识点5 {
    public static void main(String[] args) throws IOException {
        /*
        * 演示:字节输出流FileInputStream
        * 实现需求:读取test1.txt里面的数据
        *
        * 步骤:1.创建对象 2.读取数据 3.释放资源
        *
        *
        * 0*/
        File file=new File("C:\\Users\\13296\\Java code\\" +
                "basic-code3\\JHC\\spider\\IO流\\test15.txt");
        FileInputStream fis=new FileInputStream(file);
        int read = fis.read();
        System.out.println(read);
        fis.close();


        //细节:如果路径不对 不存在这个文件夹 读取要报错
        //为什么写的时候遇到空文件夹 Java要创建 而读的时候Java不创建呢
        //因为数据一个在内存里面 一个在文件里面
        //创建一个空的文件夹也读不到数据没意义

        //细节:一次读一个,返回的是ASCLL上的数字
        //如果读到末尾,read返回-1

        //使用完一样要释放资源


        //read()读取数据且移动指针







    }
}
