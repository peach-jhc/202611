package IO流;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class 知识点65 {
    public static void main(String[] args) throws IOException {
        /*
         * readFileToString()读取文件中的数据变成字符串
         * write()写出数据
          */

        //readFileToString()读取文件中的数据变成字符串
        String string = FileUtils.readFileToString(new File("C:\\Users\\13296\\Desktop\\压缩\\学习资料\\诗句.txt"));
        System.out.println(string);

        //write()写出数据
        File file = new File("C:\\Users\\13296\\Desktop\\压缩\\学习资料\\诗句.txt");
        String data = "这是一些要写入文件的数据";

        // 写入数据并指定编码为 UTF-8
        FileUtils.write(file, data, StandardCharsets.UTF_8);


    }
}
