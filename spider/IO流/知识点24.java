package IO流;

import java.io.*;

public class 知识点24 {
    public static void main(String[] args) throws IOException {
        //BufferedReader:字符缓冲流 //readLine():一行一行读取数据,没有能读的返回null
        //BufferedWrite:字符缓冲流 //newLine():跨平台的换行

        //创建字符缓冲输入流对象
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\test1.txt"));
        //2.读取数据
        String str1=br.readLine();
        System.out.println(str1);
        //readLine()是读到回车结束,但是不会把回车读到内存当中
        String str2=br.readLine();
        System.out.println(str2);

        br.close();

    }
}
