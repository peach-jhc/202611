package File概述和构造方法;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class 知识点6 {
    public static void main(String[] args) throws IOException {
        //createNewFile():创建新的空文件
        //mkdir():创建单级文件夹
        //mkdirs():创建多级文件夹
        //delete():删除文件 空文件夹 不走回收站

        //createNewFile:创建一个空文件
        //细节1:如果当前路径下不存在,则返回truee创建成功
        //     如果存在返回false

        //细节2:如果创建的文件夹的父级路径不存在
        //     则返回IOException (系统找不到路径)

        //细节3:createNewFile创建的一定是文件
        //     如果没指定后缀,就是创建没后缀的空白文件

        File f1 = new File("C:\\Users\\13296\\Desktop\\exo\\创建没后缀文件");
        boolean newFile = f1.createNewFile();
        System.out.println(newFile);
        System.out.println("===================");

        //mkdir():创建单级文件夹 make directory
        //细节1:windows中路唯一,如果当前路径已经存在,那么创建false
        //细节2:mkdir只能创建单级文件夹
        File f2 = new File("C:\\Users\\13296\\Desktop\\exc");
        boolean mkdir = f2.mkdir();
        System.out.println(mkdir);
        System.out.println("===================");

        //mkdirs():创建多级文件夹
        //细节:可以创建单级 也可以多级
        File f3 = new File("C:\\Users\\13296\\Desktop\\exc\\aaa\\bbb\\ccc");
        boolean mkdirs = f3.mkdirs();
        System.out.println(mkdirs);
        System.out.println("===================");


    }
}
