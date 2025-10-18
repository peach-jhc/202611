package IO流;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class 知识点6 {
    public static void main(String[] args) throws IOException {
        //循环读取
        File file=new File("C:\\Users\\" +
                "13296\\Java code\\" +
                "basic-code3\\JHC\\" +
                "spider\\IO流\\test.txt");
        FileInputStream fis=new FileInputStream(file);
        //循环读取
        int b;
        while((b=fis.read())!=-1)
        {
            System.out.print((char)b);
        }
        //释放资源
        fis.close();
     //细节:必须定义第三方变量 因为read()和迭代器一样只能用一次 用第二次就要出问题
    }
}
