package IO流;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class 知识点26 {
    public static void main(String[] args) throws IOException {
        //BufferedWrite:字符缓冲流 //newLine():跨平台的换行
        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\test换行.txt",true));
bw.write("鸡巴");
bw.newLine();
bw.write("硬了,日陈注");
bw.newLine();
bw.close();
    }
}
