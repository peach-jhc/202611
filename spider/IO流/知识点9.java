package IO流;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点9 {
    public static void main(String[] args) throws IOException {
        //我现在要拷贝一个大视频249mb 使用数组拷贝
        //文件拷贝 将一个位置的.mp4拷贝在另一个文件
        long start = System.currentTimeMillis();
        FileInputStream fis=new FileInputStream("C:\\Users\\13296\\" +
                "Desktop\\英雄联盟精彩回放\\sys1.mp4");
        FileOutputStream fos=new FileOutputStream("C:\\Users\\13296\\" +
                "Java code\\basic-code3\\JHC\\spider\\IO流\\copy1.mp4");
        byte[]arr=new byte[1024*1024*5];//一次拷贝5Mb
        int len;//记录每次读取次数
        while((len=fis.read(arr))!=-1)
        {
            fos.write(arr,0,len);
        }
        fis.close();
        fos.close();
        long end = System.currentTimeMillis();
        System.out.println("拷贝成功耗时:"+(end-start)+"ms");//差不多需要50秒钟,也就是五万毫秒

    }
}
