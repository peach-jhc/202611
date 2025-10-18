package File概述和构造方法;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;

public class 知识点10 {
    public static void main(String[] args) {
        //listRoots():列出可用的文件系统根
        //list():获取当前路径下的所有内容
        //list(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //listFiles():获取当前路径下的所有内容(掌握)
        //listFiles(FileFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //listFiles(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //其他了解

        //静态listRoots():获取系统中所有的盘符
        File[] files = File.listRoots();
        System.out.println(Arrays.toString(files));
        System.out.println("========================");

        //list():获取当前路径下的所有内容
        File f=new File("C:\\Users\\13296\\Desktop\\exo");
        String[] list = f.list();
        System.out.println(Arrays.toString(list));
        System.out.println("========================");


        //list(FilenameFilter filter):利用文件名过滤器获取当前路径下的所有内容
        //accpet方法的形参:依次表示exo里面每个文件夹或者文件
        //参数一:父级路径
        //参数二:子级路径 就是你想保留的东西
        //返回值:如果是true 全部要
        //      反之全部不要
        File f1=new File("C:\\Users\\13296\\Desktop\\exo");
        String[] list1 = f1.list(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
               File str=new File(dir,name);
               if(str.isFile()&&name.endsWith(".txt")){
                   return true;
               }else{
                   return false;
               }
            }
        });
        System.out.println(Arrays.toString(list1));
        System.out.println("========================");
    }
}
