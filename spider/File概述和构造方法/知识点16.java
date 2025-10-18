package File概述和构造方法;

import java.io.File;
import java.io.IOException;

public class 知识点16 {
    public static void main(String[] args) throws IOException {
        //在当前模块下的aaa文件夹 创建一个a.txt文件
        // 确定目标文件夹路径
        File f = new File("File概述和构造方法\\aaa");

        // 检查文件夹是否存在
        if (!f.exists()) {
            boolean mkdirs = f.mkdirs();
            System.out.println("父目录是否创建成功: " + mkdirs);
        } else {
            System.out.println("父目录已存在: " + f.getAbsolutePath());
        }

        // 确定目标文件路径
        File str = new File(f, "a.txt");

        // 检查文件是否存在
        if (!str.exists()) {
            boolean newFile = str.createNewFile();
            System.out.println("文件是否创建成功: " + newFile);
        } else {
            System.out.println("文件已存在: " + str.getAbsolutePath());
        }

        System.out.println("文件路径: " + str.getAbsolutePath());

        System.out.println("===================");
        File f1=new File("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\File概述和构造方法\\Java测试题");

       f1.mkdirs();

    }
}
