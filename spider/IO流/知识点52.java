package IO流;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;

public class 知识点52 {
    public static void main(String[] args) throws FileNotFoundException {
        //1. 创建对象
        PrintStream out = new PrintStream(new FileOutputStream("C:\\Users\\13296\\Desktop\\exo\\16.txt"),true, Charset.forName("UTF-8"));

        //2.写数据
        out.println(100);//写出+自动刷新+自动换行
        out.print(99);//写出+自动刷新
        out.println();
        out.printf("%s 爱上了 %s","冯国梅","吉航程");//带有占位符

        out.close();

    }
}
