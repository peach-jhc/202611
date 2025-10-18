package 单列集合;

import 继承.Fu;

import java.util.ArrayList;

public class 知识点30 {
    public static void main(String[] args) {
        //泛型不具备继承性,但是数据具备继承性

        //1.创建集合对象
        ArrayList<Ye> list=new ArrayList<>();
        ArrayList<Fu> list1=new ArrayList<>();
        ArrayList<Zu> list2=new ArrayList<>();
        //2.调用method方法
        method(list);
        /*method(list1);
        method(list2);*/
        //这里传递父亲和儿子都不行,只有爷爷可以,所以泛型不具备继承性

        //3.数据具备继承性
        list.add(new Ye());
        list.add(new FU());
        list.add(new Zu());


    }

    public static void method(ArrayList<Ye> list){
        System.out.println("哈哈哈");
    }
}
class Ye{

}

class FU extends Ye{

}
class Zu extends FU{

}
