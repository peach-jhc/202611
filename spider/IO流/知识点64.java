package IO流;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class 知识点64 {
    public static void main(String[] args) throws IOException {
        /*
        *  * deleteDirectory()删除文件夹
         * cleanDirectory()清空文件夹
        * */

        //deleteDirectory()删除文件夹:就是delete功能
        FileUtils.deleteDirectory(new File("C:\\Users\\13296\\Desktop\\copyexo\\exo"));
        //cleanDirectory()清空文件夹:只清空 不删除文件夹
        FileUtils.cleanDirectory(new File("C:\\Users\\13296\\Desktop\\copyexo\\重修复习资料"));
    }
}
