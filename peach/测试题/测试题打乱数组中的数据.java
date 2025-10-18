package 测试题;

import java.util.Random;

public class 测试题打乱数组中的数据 {
    public static void main(String[] args) {
        //定义一个数组存储1-5,打乱数据的顺序
        //难点
        //如何获取数组中的随机索引
        int []arr={1,2,3,4,5,6,7,8,9};
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            //获取随机索引值
            int 随机索引=rand.nextInt(arr.length);
            int 临时=arr[i];
            arr[i]=arr[随机索引];
            arr[随机索引]=临时;


        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

        }

    }
}
