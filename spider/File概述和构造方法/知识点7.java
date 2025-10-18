package File概述和构造方法;

import java.io.File;

public class 知识点7 {
    public static void main(String[] args) {
        //delete
        //如果删除文件 直接删除 不走回收站
        //如果删除空文件夹 直接删除 不走回收站
        //如果删除有内容的文件夹 删除失败
        File f3 = new File("C:\\Users\\13296\\Desktop\\exc\\aaa\\bbb\\ccc");
        boolean delete = f3.delete();
        System.out.println(delete);

        File f1=new File("C:\\Users\\13296\\Desktop\\exo");
        boolean delete1 = f1.delete();
        System.out.println(delete1);

        File f2=new File("C:\\Users\\13296\\Desktop\\exo\\c.txt");
        boolean delete2 = f2.delete();
        System.out.println(delete2);


    }
}
