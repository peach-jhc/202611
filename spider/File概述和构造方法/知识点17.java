package File概述和构造方法;

import java.io.File;

public class 知识点17 {
    public static void main(String[] args) {
        //定义一个方法找exo文件里是否以docx结尾的文件
        //暂时不考虑其子文件夹

        File f=new File("C:\\Users\\13296\\Desktop\\exo");
        File[] files = f.listFiles();
        for (File file : files) {
 if (file.isFile()&&file.getName().endsWith(".docx")) {
    System.out.println(file.getName());
}
        }

    }
}
