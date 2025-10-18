package IO流;

import java.io.*;
import java.nio.Buffer;

public class 知识点22 {
    public static void main(String[] args) throws IOException {
        //BufferedInputStream:字节缓冲输入流
        //BufferedOutputStream:字节缓冲输出流
        //中间有个8192的缓冲区


        //1.创建缓冲流的对象
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("C:\\Users\\13296\\Desktop\\exo\\1.jpg"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\2.jpg"));
        //循环拷贝(一次一个字节)
        int b;
        while((b=bis.read())!=-1)
        {
            bos.write(b);
        }
        //关流
        bis.close();
        bos.close();
    }
}
