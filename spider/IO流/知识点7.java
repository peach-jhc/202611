package IO流;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点7 {
    public static void main(String[] args) throws IOException {
        //文件拷贝 将一个位置的.mp4拷贝在另一个文件
        FileInputStream fis=new FileInputStream("C:\\Users\\13296\\Desktop\\" +
                "英雄联盟精彩回放\\sys.mp4");
        FileOutputStream fos=new FileOutputStream("C:\\Users\\13296\\Java code\\" +
                "basic-code3\\JHC\\spider\\IO流\\copy.mp4");
        //拷贝核心思想:边读边写
        long startTime = System.currentTimeMillis();
        int b;
        while((b=fis.read())!=-1)
        {
            fos.write(b);
        }
        //先入流的后释放
        fos.close();
        fis.close();
        long endTime = System.currentTimeMillis();
        long time=endTime-startTime;
        System.out.println("copy完成,耗时"+time+"ms");
    }
}
