package IO流;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class 知识点59 {
    public static void main(String[] args) throws IOException {
        //压缩一个文件 把文件变成zip格式

        //文件位置
        File txt = new File("C:\\Users\\13296\\Desktop\\学习资料\\诗句.txt");
        //需要压缩到目的地
        File zip = new File("C:\\Users\\13296\\Desktop\\学习资料");
        tozip(txt,zip);

    }

    /*
     * 作用:压缩文件 把txt文件变成zip
     * 参数:.......
     *
     * */
    public static void tozip(File txt, File zip) throws IOException {
        //创建压缩流关联压缩包
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File(zip, "诗句.zip")));
        //创建zipentry对象,表示压缩包里面的每一个文件和文件夹
        ZipEntry ze = new ZipEntry("诗句.txt");
        //把zipentry对象放入压缩包中
        zos.putNextEntry(ze);
        //把txt文件数据写到压缩包中
        FileInputStream fis = new FileInputStream(txt);
        int b;
        while ((b = fis.read()) != -1) {
            zos.write(b);
        }
        zos.closeEntry();
        fis.close();


    }
}
