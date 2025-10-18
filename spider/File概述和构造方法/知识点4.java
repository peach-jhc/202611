package File概述和构造方法;

import java.io.File;

public class 知识点4 {
    public static void main(String[] args) {
        /*
         *length():返回文件的大小 字节数
         *getAbsolutePath():返回文件的绝对路径
         *getPath():返回定义文件时使用的路径
         *getName():返回文件的名称(带后缀)
         *lastModified():返回文件最后的修改时间(时间毫秒值)
         */

        //1.length 返回文件大小(字节数)
        //细节只能获取文件的大小,不能获取文件夹的大小
        //单位是字节,你想要其他的自己换算
        //如果要获得文件夹大小,需要把所有文件大小累加在一起
        File file1=new File("C:\\Users\\13296\\Desktop\\exo\\a.txt");
        long length = file1.length();
        System.out.println(length);
        System.out.println("=============");

        //2.getAbsolutePath():返回文件的绝对路径
        File file2=new File("C:\\Users\\13296\\Desktop\\exo\\1.jpg");
        String path1 = file2.getAbsolutePath();//就是把路径变成字符串
        System.out.println(path1);
        File file3=new File("File概述和构造方法\\1.jpg");
        String path2 = file3.getAbsolutePath();
        System.out.println(path2);//厉害之处!!!
        System.out.println("'=============='");

        //3.getPath():返回定义文件时使用的路径
        File file4=new File("C:\\Users\\13296\\Desktop\\exo\\1.jpg");
        String path3 = file4.getPath();//就是把路径变成字符串
        System.out.println(path3);
        File file5=new File("File概述和构造方法\\1.jpg");
        String path100 = file5.getPath();
        System.out.println(path100);
        //参数 你给什么他就返回啥子  而getAbsolutePath是返回的全部路径
        System.out.println("'=============='");



    }
}
