package 各种排序;

import java.util.Arrays;
import java.util.Comparator;

public class 知识点6 {
    public static void main(String[] args) {
        //定义数组存储一些字符串,利用Arrays中的sort方法进行排序
        //要求:按照字符串的长度进行排序,短的在前面,长的在后面
        String []arr={"吉航程","是","帅逼"};

        //如果以后要把数组的元素按照指定的方式排列,就要用到sort,切要指定排序的规则
        //1.内部类方法
        Arrays.sort(arr,new Comparator<String >() {
            @Override
            public int compare(String o1, String o2) {
               return o1.length()-o2.length();
            }
        });
        //2.Lambda表达式
        Arrays.sort(arr,(String o1,String o2)->{
            return o1.length()-o2.length();
        });
        //3.Lambda简写
        Arrays.sort(arr,((o1, o2) -> o1.length()-o2.length()));

        System.out.println(Arrays.toString(arr));
    }
}
