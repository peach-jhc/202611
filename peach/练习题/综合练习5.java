package 练习题;

import java.util.Random;
//在比赛中,6个评委给选手打分,分数范围0-100的整数
//选手最后的得分为:去掉自己的最高分和最低分,剩余四个评委的平均分
public class 综合练习5 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[]arr = new int[6];
        for (int i = 0; i < 6; i++)
        {int x=rand.nextInt(101);
            arr[i]=x;}
        for (int i = 0; i < arr.length; i++)
        {System.out.print(arr[i]+ "  " );}
        int sum=0;
        for (int i = 0; i < arr.length; i++)
        {sum+=arr[i];}//总分
        int Fmax=printArrMax(arr);//分数最大值
        int Fmin=printArrMin(arr);//分数最小值
        double Fshi=(double)(sum-Fmin-Fmax)/4;
        System.out.println(Fshi);}
    public static int printArrMax(int[]arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {max=arr[i];}
        }
        return max;
    }
    public static int printArrMin(int[]arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {min=arr[i];}
        }
        return min;


        }}//自己写的最满意的一篇







