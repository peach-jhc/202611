package File概述和构造方法;

import java.io.File;

public class 知识点9 {
    public static void main(String[] args) {
        //listFiles():获取且遍历 获取路径下的所有内容
        //如果调用者file表示的路径不存在 返回null
        //如果是文件 返回null
        //如果是空文件 返回长度为0的数组
        //如果有内容 将所有文件和文件夹路径放在File数组中返回
        //如果有隐藏内容 将所有文件和文件夹路径放在File数组中返回 包含隐藏文件
        //如果File表示的路径需要权限才能访问 返回null
        File f=new File("C:\\Users\\13296\\Desktop\\60");
        File[] files = f.listFiles();
        for (File
             x: files) {
            //x表示文件夹下面的所有内容 放在数组给你返回
            System.out.println(x);
        }
    }
}
