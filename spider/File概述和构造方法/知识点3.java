package File概述和构造方法;

import java.io.File;

public class 知识点3 {
    public static void main(String[] args) {
        /*
         * exists():判断是否存在
         * isFile():判断是否是文件
         * isDirectory():判断是否是文件夹
         */


        //1.对一个文件的路径进行判断
        File file=new File("C:\\Users\\13296\\Desktop\\exo\\a.txt");
        boolean exists = file.exists();//判断是否存在
        System.out.println(exists);//true
        boolean directory = file.isFile();//判断是否为文件2
        System.out.println(directory);//true
        boolean directory1 = file.isDirectory();//判断是否为文件夹
        System.out.println(directory1);//false
        System.out.println("============");

        //2.对一个文件夹的路径进行判断
        File file1=new File("C:\\Users\\13296\\Desktop\\exo");
        boolean exists1 = file1.exists();//判断是否存在
        System.out.println(exists1);//true
        boolean directory3 = file1.isFile();//判断是否为文件
        System.out.println(directory3);//false
        boolean directory2 = file1.isDirectory();//判断是否为文件夹
        System.out.println(directory2);//true
        System.out.println("============");
        //3.对一个不存在路径进行判断
        File file2=new File("C:\\Users\\13296\\Desktop\\exo1");
        boolean exists2 = file2.exists();//判断是否存在
        System.out.println(exists2);//false
        boolean directory4 = file2.isFile();//判断是否为文件
        System.out.println(directory4);//false
        boolean directory5 = file2.isDirectory();//判断是否为文件夹
        System.out.println(directory5);//false

    }
}
