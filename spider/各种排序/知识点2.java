package 各种排序;

import java.util.Arrays;
import java.util.Comparator;

public class 知识点2 {
    public static void main(String[] args) {
        //public static void sort(数组,排序规则) 按照指定的规则排序
        //细节:只能给引用数据类型的数组排序 如果是基本数据类型 要变成包装类

        Integer[]arr={2,3,1,5,6,7,8,4,9,};
        //第二个规则参数 是个接口,所以调用方法的时候要传递这个类的实现类对象,作为排序规则
        //但是这个实现类我只需要使用一次,没必要单独去写一个类,直接用匿名内部类

        //sort底层是插入排序+二分查找方式排序的
        //默认把0索引当成有序的 其他的1-arr.length-1都是无序的
        //遍历无序的序列得到里面的每个元素,假如当前遍历的元素是a元素
        //把a往有序序列中插入,在插入的时候,是利用二分查找确定a元素的插入点
        //拿着a元素,跟插入点的元素进行比较,比较的规则就是compare方法的方法体
        //如果方法的返回值是负数,就继续拿着a和前面的进行比较,如果是正数拿着a继续跟后面的比较
        //如果是0也是跟后面进行比较

        //compare方法的形参:
        //o1:表示在无序序列中,遍历得到的每一个元素
        //o2:有序序列中的元素,

        //返回值:
        //负数:表示当前要插入的元素是小的 需要放在前面
        //正数:表示当前要插入的元素是大的. 需要放在后面
        //0:表示当前要插入的元素跟现在的元素比是一样的,也要放在后面,

        //简单理解:o1-o2升序排列
        //o2-o1升序排列
        Arrays.sort(arr,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                System.out.println("------------------");
                System.out.println("o1: " + o1);
                System.out.println("o2: " + o2);
                return o2-o1;
            }
        });
        System.out.println(Arrays.toString(arr));
    }
}
