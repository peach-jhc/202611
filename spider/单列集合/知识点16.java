package 单列集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class 知识点16 {
    public static void main(String[] args) {
        //迭代器细节:
        //1.迭代器已经指向空,再强调用next方法,会报错 NoSuchELEMTexcePtion
        //2.迭代器遍历完毕,指针不会复位 如果还想把这个集合遍历一遍,只能再获取一个迭代器对象重复操作
        //3.循环中只能用一个next方法,如果想多次使用遍历到的元素 就只能创建一个变量去记录
        //4.迭代器遍历的时候,不能用集合的方法去添加和删除元素(当成结论,删除可以用迭代器的删除方式,添加暂时没办法)

        Collection<String> collection = new ArrayList();
        collection.add("a");
        collection.add("b");
        collection.add("c");
        collection.add("d");

        Iterator<String> iterator = collection.iterator();

        while (iterator.hasNext()) {

            System.out.println(iterator.next());
        }
        //当上面的循环结束之后 指针已经指向了没有元素的位置
        System.out.println("1.迭代器已经指向空,再强调用next方法,会报错 NoSuchELEMTexcePtion\n");
        //System.out.println(iterator.next());//报错没有元素异常

        System.out.println("2.迭代器遍历完毕,指针不会复位 如果还想把这个集合遍历一遍,只能再获取一个迭代器对象重复操作");
        System.out.println(iterator.hasNext());//false 已经在没有元素的位置






    }
}
