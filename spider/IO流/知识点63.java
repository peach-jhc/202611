package IO流;

import org.apache.commons.io.FileUtils;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class 知识点63 {
    public static void main(String[] args) throws IOException {
              /*

                  *FileUtils类
                  *类名点就行了
                  *copyDirectory()复制文件夹
                  * */
        //*copyDirectory()复制文件夹:直接拷贝
        File src=new File("C:\\Users\\13296\\Desktop\\exo");
        File dest=new File("C:\\Users\\13296\\Desktop\\copyexo");
        FileUtils.copyDirectory(src,dest);
        //copyDirectoryToDirectory()复制文件夹:把整个文件夹拷贝在目的地中

        FileUtils.copyDirectoryToDirectory(src,dest);
    }
}
