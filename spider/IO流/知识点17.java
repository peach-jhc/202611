package IO流;

import java.io.FileWriter;
import java.io.IOException;

public class 知识点17 {
    public static void main(String[] args) throws IOException {
        //Write一次写一个数组
        char[]arr={'a','b','c','d','e','f','g','h'};
        FileWriter fw = new FileWriter("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\test101.txt");
        fw.write(arr);
        fw.close();
    }
}
