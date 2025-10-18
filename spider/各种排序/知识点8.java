package 各种排序;

import java.util.Arrays;

public class 知识点8 {
    public static void main(String[] args) {
        //不死神兔
        //有一对兔子,从出生三个月后每月生一对兔子,小兔子三个月后又生一对兔子,
        //请问12个月后,一共有好多对兔子? (假设兔子都不死)
        //斐波那契数列:从第三个数据开始,是前两个的和

        //求解1:已找到规律,创建一个12长度的数组,手动给0,1索引赋值
        //然后用循环求到后面的索引的数字
        int[]arr = new int[12];
        arr[0] = 1;
        arr[1] = 1;
            for (int i = 2; i < 12; i++) {
                arr[i] = arr[i - 1] + arr[i - 2];
            }
        System.out.println("-------解法1-----------");
        System.out.println(Arrays.toString(arr));



        System.out.println("-------解法2-----------");
        //求解2:已找到规律,用递归的方式去完成
        //12=11+10
        //11=10+9
        //10=9+8
        //...
        //2=1出口
        //1=1
        System.out.println(method(12));


    }

    public static int method(int num){
    if(num==1||num==2){return 1;}
    return method(num-1)+method(num-2);
    }

}
