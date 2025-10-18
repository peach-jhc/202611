package 单列集合;

import java.util.Arrays;

public class 知识点26 {
    public static void main(String[] args) {
        //泛型可以写在类后面--->泛型类
        //泛型可以写在方法后面--->泛型方法
        //泛型可以写在接口后面--->泛型接口

        //泛型类

        MyArrylist<String>list = new MyArrylist<String>();
        list.add("吉航程");
        System.out.println(list);
        System.out.println("------------------------");
        MyArrylist<Integer> list1=new MyArrylist<Integer>();
        list1.add(1);
        System.out.println(list1.toString());

    }
}
//泛型类:当我编写一个类,如果不确定类型,那么这个类就可以定义为泛型类,
class MyArrylist<E>{
    Object[]obj=new Object[27];
    int size=0;
    public boolean add( E e) {
        //E表示不确定类型,该类型在类名后面已经定义过
        //e是形参的名字 变量名
        obj[size++]=e;
        size++;
        return true;
    }
    public E get(int index) {
        return (E)obj[index];
    }
    public String toString(){
        return Arrays.toString(obj);
    }
}
