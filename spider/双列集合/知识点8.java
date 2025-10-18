package 双列集合;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class 知识点8 {
    public static void main(String[] args) {
        //LinkHashMap是HashMap的子类
        //无额外方法
        //特点:有序,不重复,无索引
        //但他有序:底层索然是哈希表,但是每个键对元素又额外多了一个双链表
        //因为这个机制,它存取有序

        LinkedHashMap<String, Integer> link=new LinkedHashMap<String, Integer>();
        link.put("吉航程",23);
        link.put("jhc",24);
        link.put("JHC",25);
        System.out.println(link);





    }
}
