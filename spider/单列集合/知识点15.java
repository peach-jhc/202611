package 单列集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class 知识点15 {
    public static void main(String[] args) {
        //collection的遍历方式:
        //迭代器遍历:不依赖索引
        //增强for遍历:
        //Lambda表达式遍历:

        System.out.println("迭代器遍历");
        //获取迭代器:Iterator<E>iterator();
        //intertor.hasNext:判断是否有元素 有返回true 没返回false
        //intertor.next:获取当前位置元素,且指针对象下移一个位置

        //1.创建集合且添加元素
         Collection<String> collection = new ArrayList();
         collection.add("a");
         collection.add("b");
         collection.add("c");
         collection.add("d");
         //获取迭代器对象,用集合对象点上iterator 会返回迭代器对象
        //迭代器就是一个箭头默认指向0索引
        Iterator<String> iterator = collection.iterator();
        //3.利用循环不断获取集合中的每一个元素
        while (iterator.hasNext()) {
            //next做了两件事情:获取元素 且移动指针
            System.out.println(iterator.next());
        }


    }
}
