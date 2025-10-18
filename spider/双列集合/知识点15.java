package 双列集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点15 {
    public static void main(String[] args) {
        //Collections:是集合的工具类
        //addAll:集合的批量添加
        //shuffle":打乱
        //sort:排序
        //binarySearch:二分查找法查找元素
        //copy:拷贝集合中的元素
        //fill:使用指定的元素填充集合
        //max/min:根据大小排序
        //swap:交换集合中指定位置的元素

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"吉航程","吉航程","99","吉航程","吉航程","吉航程","吉航程","吉航程","吉航程");
        System.out.println(list);

        Collections.shuffle(list);
        System.out.println(list);



    }
}
