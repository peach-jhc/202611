package 练习题;

import java.util.Random;

public class 综合练习题8 {
    public static void main(String[] args) {
        //给你一个数字 解密 练习7反之

        //1.定义一个随机密码
        int[]arr=new int[4];
        Random rand=new Random();
        for (int i = 0; i < arr.length; i++) {
            int number=rand.nextInt(9);
            arr[i]=number;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("随机生成的密码为"+arr[i]);
        }

        //2.倒转数组
        for (int i = 0,j=arr.length-1; i < j; i++,j--) {
            int x=arr[i];
            arr[i]=arr[j];
            arr[j]=x;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("密码倒转为"+arr[i]);
        }
        //5-9=本身 0-4=本身+10
        int Arr[]=new int[arr.length];
        for (int i = 0; i < Arr.length; i++) {
            if(arr[i]>=5&&arr[i]<=9){
                Arr[i]=arr[i]-5;
            }
            else if(arr[i]>=0&&arr[i]<=4){
                Arr[i]=arr[i]+5;
            }
        }
        for (int i = 0; i < Arr.length; i++) {
            System.out.println("密码解密后为"+Arr[i]);
        }


    }
}
