package IO流;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class 知识点83 {
    public static void main(String[] args) throws IOException {
        //读取本地文件properties里的数据
        Properties prop = new Properties();
        prop.load(new FileReader("C:\\Users\\13296\\Desktop\\123\\properties.txt"));
        System.out.println(prop);
    }
}
