package IO流;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点2 {
    public static void main(String[] args) throws IOException {
        File file = new File("C:\\Users\\13296\\Java" +
                " code\\basic-code3\\JHC\\spider\\IO流\\test15.txt");


        //演示字节输入流FileOutputStream
        //1.创建对象 2.写入数据 3.释放资源
        FileOutputStream fos = new FileOutputStream(file);
        fos.write(97);
        fos.close();
        /*
        * 细节:
        * 1.创建字节输出对象流
        * 参数是字符串表示的路径和File对象都行
        * 如果文件不存在会自动创建一个新的文件,但是必须保证他父级路径存在
        * 如果文件已经存在则清空文件内容,录入你io流的内容
        *
        * 2.写数据
        * write方法参数是整数,但是实际写到本地上的是整数对应的0ASCLL码 97-->a
        *
        * 3.释放资源
        * 每次写完都要释放资源
        * 不写这一句 Java一直占用这个文件
        *
        *
        *
        * */

    }
}
