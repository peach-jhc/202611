package IO流;

import java.io.*;

public class 知识点37 {
    public static void main(String[] args) throws IOException {
        //利用字符流读取中文数据,每次读一行,且不能出现乱码
        //提示:字符流直接读取中文肯定会出现乱码的
        //先用把字符流转换成字节流 再用字节缓冲流特有的读取一行的方式

        BufferedReader br =
                new BufferedReader(new
                        InputStreamReader
                        (new FileInputStream
                                ("C:\\Users\\13296\\Java code" +
                                        "\\basic-code3\\JHC\\spider\\" +
                                        "IO流\\test出师表.txt")));
        String line;
        while((line=br.readLine())!=null)
        {
            System.out.println(line);
        }
        br.close();
    }
}
