import java.util.ArrayList;


import java.util.ArrayList;

public class 知识点27 {
    public static void main(String[] args) {
        //泛型方法
        //问题:方法中形参类型不确定时
        //解决方案:在类名后面 定义泛型类 然后泛型类里面的所有方法可以供所有类型用,所有地方都可以用
        //解放方案2:在方法后 定义泛型方法, 但只能在本方法用
        //格式:修饰符<类型>返回值类型 方法名(类型 变量名)
        ArrayList<String> list = new ArrayList<>();
        ListUtil.addAll(list,"吉航程","是一个","有钱的","大帅哥");
        ArrayList<Integer> list1 = new ArrayList<>();
        ListUtil.addAll(list1,999888777,6,66,555,444,333,222,111,888);
        System.out.println(list);
        System.out.println(list1);

    }
}
/*
定义一个工具类ListUtil,类中定义一个静态方法AddAll,用来添加多个集合的元素
* */
class ListUtil{
    private ListUtil(){};//私有化
    public static<E> void addAll(ArrayList<E> list, E...e){
        for (E element : e) {
            list.add(element);
        }

    }

}