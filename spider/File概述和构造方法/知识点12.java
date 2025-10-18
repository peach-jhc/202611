package File概述和构造方法;

import java.io.File;

public class 知识点12 {
    public static void main(String[] args) {
        //listFiles():获取当前路径下的所有内容(掌握)
        //listFiles(FileFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //listFiles(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容

        //listFiles():获取当前路径下的所有内容(掌握)
        File f1=new File("C:\\Users\\13296\\Desktop\\exo");
        File[] files = f1.listFiles();
        for (File file : files) {
            if (file.isFile()&&file.getName().endsWith(".txt")) {
                System.out.println(file.getName());
            }
        }
    }
}
