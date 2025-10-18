package 练习题;

import java.util.Random;

public class 综合练习题10 {
    public static void main(String[] args) {
        //综合练习9一样的

        //分析思路:要完成随机抽奖,可以把原来的数组便利 每一次生成一个随机书作为他的索引 然后再用i和随机索引交换
        //反正交换五次,然后这个数组里面的元素只是交换而已 也不得重复
         int[]arr={2,588,888,1000,10000};
        Random r=new Random();
        for (int i = 0; i < arr.length; i++) {
            int x=r.nextInt(arr.length);
            int y=arr[x];
            arr[x]=arr[i];
            arr[i]=y;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+"元已经抽出");
        }
    }
}//简单多了些
