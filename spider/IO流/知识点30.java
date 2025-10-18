package IO流;

import java.io.*;

public class 知识点30 {
    public static void main(String[] args) throws IOException {
        //字节缓冲流(一次一字节)
        //拷贝文件 统计用时
        long s = System.currentTimeMillis();
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("C:\\Users\\13296\\Desktop\\exo\\重修复习资料\\ll.wav"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\c\\vv.wav"));
        int x;
        while((x=bis.read())!=-1)
        {
            bos.write(x);
        }

        bis.close();

        bos.close();
        long e = System.currentTimeMillis();
        System.out.println("音频拷贝完成! 耗时"+(e-s)+"ms");
        //192ms

    }
}
