package 练习题;

import java.util.Random;

public class 综合练习题9 {
    public static void main(String[] args) {
        //抽奖,奖品现金红包为2,588,888,1000,10000四个等级
        //请使用代码模拟抽奖,打印出每个奖项,奖项的出现顺序随机且不重复

        //分析
        //1.定义数组为奖品等级,定义新的数组存储抽奖结果
        int []arr={2,588,888,1000,10000};
        int []newarr=new int[arr.length];
        //3.抽奖5次
        Random r=new Random();
        for (int i = 0; i < 5;) {
            int randomIndex=r.nextInt(arr.length);
            int prize=arr[randomIndex];
            //判断prize在Arr是否存在,存在重新抽取,不存在就存入
            if(!method(newarr, prize)) {
                newarr[i]=prize;
                ;i++;
            }


        }
        for (int i = 0; i < newarr.length; i++) {
            System.out.println(newarr[i]+"元被抽出了");
        }




        }
        //判断prize在数组中是否存在,true存在 false不存在
    public static boolean method(int[]arr,int prize){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==prize){
                return true;
            }
        }return false;
    }

    }//这道题有点烦,想简单了点 练习题10是这道题的优化代码


