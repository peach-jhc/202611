package IO流;

import java.io.*;

public class 知识点23 {
    public static void main(String[] args) throws IOException {
        //1.创建缓冲流的对象
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("C:\\Users\\13296\\Desktop\\exo\\1.jpg"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\3.jpg"));
        //循环拷贝(一次一个字节)
        int b;
        byte[]arr=new byte[1024];
        while((b=bis.read(arr))!=-1)
        {
            bos.write(arr,0,b);
        }
        //关流
        bis.close();
        bos.close();
    }
}
