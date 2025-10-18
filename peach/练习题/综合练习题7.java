package 练习题;

import java.util.Random;

public class 综合练习题7 {
    public static void main(String[] args) {
        //某系统数字密码(大于0),比如1973,采用加密方式进行传输
        //规则如下:先得到每位数,每个数+5再对10取模,最后讲所有的数组倒转

        //1.随机定义一个随机符合密码的数组
        int[]arr = new int[4];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            int x=rand.nextInt(9)+1;
            arr[i]=x;}
        for (int i = 0; i < arr.length; i++) {
            System.out.println("随机密码原始数据为"+arr[i]+"\t");
        }
            //2.定义一个数组使数字对10取模得到一个新的数组
            int[]Arr=get10( arr);
        for (int i = 0; i < Arr.length; i++) {
            System.out.println("原始数据+5模10为"+Arr[i]+"\t");
        }
            //3.将所有数字倒转
        for (int i = 0,j= Arr.length-1;i<j; i++,j--) {
            int x=Arr[i];
            Arr[i]=Arr[j];
            Arr[j]=x;
        }
        //4.拼接成一个四位数
         int number=0;
         for (int i = 0; i < Arr.length; i++) {

            number=number*10+Arr[i];
         }

             System.out.println("最终的密码为"+number);

    }
    public static int[] get10( int[]arr){
        int[]Arr=new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            Arr[i]=(arr[i]+5)%10;
        }return Arr;
    }
}//自己写的 还行吧

//4 3 5 2
//4
//40++=43
//430+5=435
//435*10+2=4352



//逆向思维,