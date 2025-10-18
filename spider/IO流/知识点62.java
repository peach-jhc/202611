package IO流;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class 知识点62 {
    public static void main(String[] args) throws IOException {
        /*我已经关联了jar包在当前项目*/

        /*
        * FileUtils类
        * 类名点就行了
        * copyFile()复制文件
        * copyDirectory()复制文件夹
        * copyDirectoryToDirectory()复制文件夹
        * deleteDirectory()删除文件夹
        * cleanDirectory()清空文件夹
        * readFileToString()读取文件中的数据变成字符串
        * write()写出数据
        *
        *
        * */

        //copyFile()复制文件
        File src=new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\a.txt");
        File dest=new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\IO流\\copyA.txt");
        FileUtils.copyFile(src,dest);






    }
}
