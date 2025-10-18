package 单列集合;

import 多态.Student;

import java.util.ArrayList;

public class 知识点31 {
    public static void main(String[] args) {
        //需求:定义一个方法,形参是一个集合,但是集合中的数据类型不确定

        ArrayList<Ye> list=new ArrayList<>();
        ArrayList<FU> list1=new ArrayList<>();
        ArrayList<Zu> list2=new ArrayList<>();
        ArrayList<Student>list3=new ArrayList<>();

        //三个都没问题
        //但是所有类型都行 不止是爷父子
        method(list);
        method(list1);
        method(list2);
        //method(list3);//这个不是我想要的类型

        //但是我只想要爷父子类型
        //此时使用通配符 ? 也表示不确定 但是可以限定类型
        //? extends E:表示可以传递E和E的所有子类
        //? super E:表示可以传递E或者E所有父类

        //使用场景:
        //如果我们定义方法,类,接口的时候,类型不确定,就可以定义泛型类,泛型方法,泛型接口
        //如果类型不确定,但是能知道只能传递某个继承体系中的,就可以用泛型通配符
    }
    public static<E> void method(ArrayList<? extends Ye> list){


    }
}

