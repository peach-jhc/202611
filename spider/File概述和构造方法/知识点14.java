package File概述和构造方法;

import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;

public class 知识点14 {
    public static void main(String[] args) {
        //listFiles(FileFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //listFiles(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容
        File f1=new File("C:\\Users\\13296\\Desktop\\exo");
        File[] files = f1.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                if(pathname.isFile()&&pathname.getName().endsWith(".txt")){
                    return true;
                }else{
                    return false;
                }
            }
        });
        System.out.println(Arrays.toString(files));
    }
}
