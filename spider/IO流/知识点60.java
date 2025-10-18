package IO流;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class 知识点60 {
    public static void main(String[] args) throws IOException {
        // 把文件夹变成压缩包

        // 源文件夹路径
        File f = new File("C:\\Users\\13296\\Desktop\\压缩\\学习资料");
        // 获取源文件夹的父级路径
        File parentFile = f.getParentFile();
        // 压缩包的路径
        File f1 = new File(parentFile, f.getName() + ".zip");

        // 创建压缩流并关联压缩包
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(f1));

        // 递归将文件夹及其中的内容压缩到压缩包
        tozip(f, zos, f.getName());

        // 释放资源
        zos.close();
    }

    /*
     * 作用：将文件夹中的每个文件和文件夹递归压缩到zip文件中
     * 参数：1. 数据源文件夹 2. 压缩流 3. 压缩包内部的路径（用来模拟文件夹结构）
     */
    public static void tozip(File f, ZipOutputStream zos, String name) throws IOException {
        // 获取文件夹中的所有文件和子文件夹
        File[] files = f.listFiles();
        for (File file : files) {
            if (file.isFile()) {
                // 如果是文件，创建ZipEntry对象表示该文件并添加到压缩流中
                ZipEntry ze = new ZipEntry(name + "\\" + file.getName());
                zos.putNextEntry(ze);

                // 使用FileInputStream读取文件内容
                FileInputStream fis = new FileInputStream(file);  // 用FileInputStream来读取文件内容
                int b;
                while ((b = fis.read()) != -1) {
                    zos.write(b);  // 将文件内容写入压缩流
                }
                fis.close();  // 关闭文件输入流
                zos.closeEntry();  // 结束当前文件条目
            } else {
                // 如果是子文件夹，递归调用tozip方法进行处理
                tozip(file, zos, name + "\\" + file.getName());  // 递归处理子文件夹
            }
        }
    }
}
