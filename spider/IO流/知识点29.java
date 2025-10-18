package IO流;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点29 {
    public static void main(String[] args) throws IOException {
        //字节基本流(一次数组字节)
        //拷贝文件 统计用时
        long s = System.currentTimeMillis();
        FileInputStream fis = new FileInputStream("C:\\Users\\13296\\Desktop\\exo\\重修复习资料\\ll.wav");
        FileOutputStream fos = new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\i\\vv.wav");

        int x;
        byte[] buffer = new byte[1024*1024*6];
        while((x=fis.read(buffer))!=-1)
        {
            fos.write(buffer,0,x);
        }

        fos.close();
        fis.close();
        long e = System.currentTimeMillis();
        System.out.println("音频拷贝完成! 耗时"+(e-s)+"ms");
        //16ms
    }
}
