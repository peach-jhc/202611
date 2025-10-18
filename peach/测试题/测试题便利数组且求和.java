package 测试题;

import java.util.Random;

public class 测试题便利数组且求和 {
    public static void main(String[] args) {
        //生成10个 1-100的随机数
        //求出所有数据的和
        //求数据的平均数
        //统计好多数据小于这个平均数

        int []arr=new int[10];
        Random rand=new Random();

        for (int i = 0; i < arr.length; i++) {
            int umber=rand.nextInt(100)+1;
            //再生成的随机数添加在数组里
            //数组名[索引]=数据;
            arr[i]=umber;
            /*System.out.println(arr[i]);*/
        }
        //遍历验证
        for (int i = 0; i < arr.length; i++) {
            System.out.println("十个随机数分别为:"+arr[i]);//一个循环干一件事就行
        }
        //求和
        int number=0;
        for (int i = 0; i < arr.length; i++) {
            number=number+arr[i];
        }
        System.out.println("数组的和为:"+number);
        //求平均值
        System.out.println("数组的平均值为:"+number/arr.length);
        int s=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<arr.length){
                s=s+1;

            }



        }
        System.out.println("数组里有"+s+"个数小于平均值");//
        for (int i = 0; i < arr.length; i++) {
            System.out.print( arr[i]+" ");//print都在一行
        }



    }}
