package IO流;

import java.io.*;
import java.nio.charset.Charset;

public class 知识点36 {
    public static void main(String[] args) throws IOException {
        //利用转换流,按照指定字符编码转换
/*
        //1.创建对象且指定字符读取
        InputStreamReader isr = new InputStreamReader
                (new FileInputStream
                ("C:\\Users\\13296\\Java code" +
                        "\\basic-code3\\JHC\\spider\\IO流\\gbk.txt")
                ,"GBK");
        //2.读取数据
        int ch;
        while((ch=isr.read())!=-1)
        {
            System.out.print((char)ch);
        }
        isr.close();*/

       FileReader fr=new FileReader("C:\\Users\\13296\\Java code" +
               "\\basic-code3\\JHC\\spider\\IO流\\gbk.txt", Charset.forName("GBK"));
        //2.读取数据
        int ch;
        while((ch=fr.read())!=-1)
        {
            System.out.print((char)ch);
        }
        fr.close();

    }


}
