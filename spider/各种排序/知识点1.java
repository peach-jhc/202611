package 各种排序;

import java.util.Arrays;

public class 知识点1 {
    public static void main(String[] args) {
        //Arrays类:对数组处理,静态修饰 类名点

        System.out.println("....toString....");
        //toString():将数组变成字符串
        int []arr={1,2,3,99,85,99,};
        System.out.println(Arrays.toString(arr));


        System.out.println("....binarySearch....");
        //binarySearch():用二分法查找数组
        //细节1:数组中的元素必须是有序的,且要求是升序
        //细节2:查找的元素存在返回的是索引
        //细节2:如果不存在返回的-插入点-1
        //这么设计为了在查找0的时候不出错
        int []arr1={1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.binarySearch(arr1, 2));//1
        System.out.println(Arrays.binarySearch(arr1, 3));//2
        System.out.println(Arrays.binarySearch(arr1, 10));//应在在-9-1=-10

        System.out.println("....copyOf()....");
        //copyOf():拷贝数组
        //细节:第一个参数表示老数组 第二个参数表示新数组的长度
        //如果长度小于老数组,部分拷贝
        //如果长度等于老数组,全部拷贝
        //如果长度大于老数组,全部拷贝且剩余的长度初始值
        int []arr3={1,2,3,99,85,99,};
        int[]arr4=Arrays.copyOf(arr3, arr3.length);
        System.out.println(Arrays.toString(arr4));
        int[]arr5=Arrays.copyOf(arr3, 2);
        System.out.println(Arrays.toString(arr5));
        int[]arr6=Arrays.copyOf(arr3, 15);
        System.out.println(Arrays.toString(arr6));

        System.out.println("....copyOfRange()....");
        //copyOfRange():拷贝数组指定范围
        //细节:包头不包尾,包左不包右
        int []arr7={1,2,3,99,85,99,};
        int[]arr8=Arrays.copyOfRange(arr7,2,arr7.length-1);
        System.out.println(Arrays.toString(arr8));



        System.out.println("....fill()....");
        //fill()填充数组
        int []arr9={1,2,3,99,85,99,};
        Arrays.fill(arr9, 99);
        System.out.println(Arrays.toString(arr9));


        System.out.println("....sort....");
        //sort():默认情况,给基本数据类型升序排列,底层使用快速排序的
        int []arr10={1,2,3,99,85,4,0,900};
        Arrays.sort(arr10);
        System.out.println(Arrays.toString(arr10));



    }
}
