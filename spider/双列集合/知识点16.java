package 双列集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点16 {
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
        Collections.addAll(list,"180","90","27","71","77");
        System.out.println("批量添加:"+list);

        Collections.sort(list);
        System.out.println("排序Comparable接口实现,还可以排序器指定:"+list);

        int i = Collections.binarySearch(list, "27");
        System.out.println("二分查找返回索引:"+i);

        ArrayList<String> list1 = new ArrayList<>(Collections.nCopies(list.size(), ""));
        Collections.copy(list1,list);
        System.out.println("要集合一样长.nCopies,新的放前面,被copy放后面"+list1);

      ArrayList<Integer> list2 = new ArrayList<>();
      Collections.addAll(list2,1000000000,1455,54,51,1,61,89,1961,65,165,1);
        Integer min = Collections.min(list2);
        System.out.println("最小值:"+min);
        Collections.max(list2);
        System.out.println("最大值:"+Collections.max(list2));

        Collections.fill(list2,999999999);
        System.out.println(list2);

        ArrayList<Integer> list3 =new ArrayList<>();
        Collections.addAll(list3,1,2,3,4,5,6,7,8,9);
        Collections.swap(list3,0,8);
        System.out.println("参数给索引 交换位置"+list3);




    }
}
