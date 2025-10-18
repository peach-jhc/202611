package IO流;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点28 {
    public static void main(String[] args) throws IOException {
        //字节基本流(一次一字节)
        //拷贝文件 统计用时
        long s = System.currentTimeMillis();
        FileInputStream fis = new FileInputStream("C:\\Users\\13296\\Desktop\\exo\\重修复习资料\\ll.wav");
        FileOutputStream fos = new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\sb\\vv.wav");

        int x;
        while((x=fis.read())!=-1)
        {
            fos.write(x);
        }

        fos.close();
        fis.close();
        long e = System.currentTimeMillis();
        System.out.println("音频拷贝完成! 耗时"+(e-s)+"ms");
        //60000ms
    }
}
