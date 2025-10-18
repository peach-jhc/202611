package 单列集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class 知识点17 {
    public static void main(String[] args) {
        System.out.println("循环中只能用一个next方法,如果想多次使用遍历到的元素 就只能创建一个变量去记录");
        Collection<String> it=new ArrayList();
        it.add("a");
        it.add("b");
        it.add("c");
        it.add("d");
        it.add("e");
        Iterator<String> iterator = it.iterator();
        while(iterator.hasNext()){
            //next的两件事 获取元素 移动指针
            //多次调用next()会报NoSuchElementException
            String next = iterator.next();
            //if(next.equals("a")){it.remove("a");} 要报错ConcurrentModificationExceptio
            //hasNext()和next()配套使用
            //用迭代器的方式删除
            if(next.equals("a")){iterator.remove();}





        }
        System.out.println(it);

    }
}
