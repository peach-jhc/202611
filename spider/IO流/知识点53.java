package IO流;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class 知识点53 {
    public static void main(String[] args) throws IOException {
        //字符打印流
        //区别:多了缓冲区 效率高 如果需要自动刷新 必须手动开启

        //构造方法,成员方法和字节打印流一样

        //1.创建字符打印流对象
        PrintWriter out = new PrintWriter(new FileWriter("C:\\Users\\13296\\Desktop\\exo\\19.txt"), true);
        //2.写出数据
        out.println("爱你");
        out.print("宝贝");//写出+自动刷新
        out.println();
        out.printf("%s 爱上了 %s","冯国梅","吉航程");//带有占位符

        out.close();
    }
}
