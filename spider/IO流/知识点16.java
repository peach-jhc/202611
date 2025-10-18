package IO流;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class 知识点16 {
    public static void main(String[] args) throws IOException {
        //FileWrite和FileOutStream创建对象细节一样

        //Write一次写一个字符 或者一次写一串字符
        FileWriter fw = new FileWriter("C:\\Users\\" +
                "13296\\Java code\\basic-code3\\JHC" +
                "\\spider\\IO流\\test101.txt");
        fw.write("你妈死了");//三个字节
        fw.close();


    }
}
