package IO流;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class 知识点14 {
    public static void main(String[] args) throws IOException {
        //字符流=字符流+字符集
        //特点:
        //输入流:一次读一个字节,遇到中文时,一次读多个字节
        //输出流:底层会把数据按照指定编码方式,变回字节再写到文件中
        //使用场景:纯文本文件


        //FileReader
        //创建对象
        FileReader fr = new FileReader("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\test1.txt");
        //读取数据 read()
        //read()方法默认一次一个字节,遇到中文三个字节
        //read():读取数据-->解码-->返回十进制
        //但是最终是把十进制作为返回值,如果要看汉字哦 就要强转
        int ch;
       while((ch=fr.read())!=-1)
       {
           System.out.print((char)ch);
       }
       fr.close();
    }
}
