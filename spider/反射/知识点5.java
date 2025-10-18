package 反射;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;

public class 知识点5 {
    public static void main(String[] args) throws IllegalAccessException, IOException {
        /*对任意对象,把对象所有的字段和值都保存在文件里*/
        chenzhu A = new chenzhu("陈注",23);
        wangfan B=new wangfan("王凡",23,"骚货");
        saveObject(A);
        saveObject(B);


    }
    public static void saveObject(Object o) throws IllegalAccessException, IOException {
          //1.获取字节码文件对象
        Class<?> aClass = o.getClass();
          //创建IO流
        BufferedWriter bw=new BufferedWriter(new FileWriter("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\spider\\反射\\a.txt",true));
         //2.获取所有成员变量
        Field[] declaredFields = aClass.getDeclaredFields();
        for (Field declaredField : declaredFields) {
            declaredField.setAccessible(true);
            //获取成员变量的名字
            String name = declaredField.getName();
            //获取成员变量的值
            Object Value = declaredField.get(o);
            bw.write(name+"="+Value);
            bw.newLine();
        }bw.close();
    }
}
