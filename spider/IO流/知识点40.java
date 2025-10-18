package IO流;

import java.awt.*;
import java.io.*;

public class 知识点40 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //反序列化流,也称对象操作输入流
        //构造方法:ObjectInputStream():把基本流变成高级流
        //成员方法:readObject():把序列化到本地文件对象,读到程序来
        //返回值类型就是那个对象 但是我object类型
        //要变成真实的类型 就强转


        //把本地文件的学生对象变回到程序里

        //1.创建反序列化流对象
        ObjectInputStream oos=new ObjectInputStream
                (new FileInputStream(
                "C:\\Users\\13296\\Desktop\\exo\\9.txt"
        ));

        //2.读取数据
        Object o = oos.readObject();
        //3.打印对象
        System.out.println(o);
        oos.close() ;


    }
}
