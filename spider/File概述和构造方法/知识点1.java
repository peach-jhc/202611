package File概述和构造方法;

import java.io.File;

public class 知识点1 {
    public static void main(String[] args) {
        //相对路径:当前项目下的路径 不带盘符
        //绝对路径:电脑存储下面的路径 带盘符


        //File对象就就表示一个路径,可以是文件路径,也可以是文件夹路径
        //这个路径可以存在.也允许是不存在的

        /*
        * 三种构造方式
        * public File(String pathname):根据文件路径 创建文件对象
        * public File(String parent,String child):
        * 根据父亲路径名字字符串和子路径名字字符串创建文件对象
        * public File(File parent,String child)
        * 根据父亲路径对应文件对象和子路径名字字符串创建文件对象
        * */

        //1.根据字符串表示的路径,变成File对象
        String str="C:\\Users\\13296\\Desktop\\exo\\a.txt";
        File file=new File(str);
        System.out.println(file);

        //2.父级路径:"C:\Users\13296\Desktop\exo"
        //子级路径:"a.txt"
        String parent="C:\\Users\\13296\\Desktop\\exo";
        String child="a.txt";

        File file1=new File(parent,child);//自动拼接
        System.out.println(file1);

        File file3=new File(parent+"\\"+child);//手动拼接
        System.out.println(file3);
        //一般用自动拼接,因为Linux分隔符是/ windows是\ 自动拼接它自己会识别

        //3.把一个File表示的路径和String表示的路径拼接
        File parent1=new File("C:\\Users\\13296\\Desktop\\exo");
        String child1="a.txt";
        File file2=new File(parent1,child1);
        System.out.println(file2);













    }
}
