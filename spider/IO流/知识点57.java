package IO流;

import java.io.*;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class 知识点57 {
    public static void main(String[] args) throws IOException {
 File zip=new File("C:\\Users\\13296\\Desktop\\sys.zip");
 File dest =new File("C:\\Users\\13296\\Desktop\\123");
    unzip(zip,dest);

    }
    public static void unzip(File zip, File dest) throws IOException {
        //解压的本质就是:把压缩包里面每个文件或者文件夹读出来,然后按层级拷贝在目的地当中

        //创建一个压缩流用来读取压缩包中的数据
        ZipInputStream zis = new ZipInputStream(new FileInputStream(zip), Charset.forName("GBK"));
        //要先获取到压缩包里面的每一个zipentry对象

        ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null) {
            if (entry.isDirectory()) {
                //文件夹:需要在 目的地dest创建同样一个文件夹
                File f = new File(dest, entry.toString());
                f.mkdirs();

            }else{
                //需要读取压缩包的文件,切拷贝在dest文件夹中(按目录层级存放)
                FileOutputStream f1=new FileOutputStream(new File(dest, entry.toString()));
                int b;
                while ((b = zis.read()) != -1) {
                    f1.write(b);
                }
                f1.close();
                //表示压缩包中的一个文件处理完成
                zis.closeEntry();


            }
        }zis.close();
    }
}
