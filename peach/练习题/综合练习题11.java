package 练习题;

import java.util.Random;
import java.util.Scanner;

public class 综合练习题11 {
    public static void main(String[] args) {
        //双色球号码 6个红号 1个蓝号共同组成
        //红色的号码1-33选
        //蓝色的号码1-16选

        /*
        一等奖红球中6 蓝球1 1000w
        二等奖红球中6 蓝球0 500w
        三等奖红球中5 蓝球1 3000

        四等奖红球中5 蓝球  200
        四等奖红球中4 蓝球1 200

        五等奖红球中4 蓝球0 10
        五等奖红球中3 蓝球1 10

        六等奖红球中2 蓝球1 5
        六等奖红球中1 蓝球1 5
        六等奖红球中0 蓝球1 1000w




        */



        //1.让用户输入买的双色球号码
        int [] userInputNumber=userInputNumber();
        for (int i = 0; i < userInputNumber.length; i++) {
            System.out.println("你购买的号码为"+userInputNumber[i]+"  ");
        }
        System.out.println(". . . . . . . . .  . . . . . . . .. . . . . . . . . . . . . .. . ");
        //2.让系统生成双色球中奖号码
        int[]arr=createNumber();

        for (int i = 0; i < arr.length; i++) {
            System.out.println("双色球中奖号码为"+arr[i]+"  ");
        }


        ///3.判断是中奖?几等奖??
        //红球 蓝球 各自判断,
        //判断红球
        int redCount=0;
        int blueCount=0;
        for (int i = 0; i < userInputNumber.length-1; i++) {
            int redNumber=userInputNumber[i];
            for (int i1 = 0; i1 < arr.length-1; i1++) {
                if(redNumber==arr[i1]) {
                    redCount++;break;
                }
            }
        }//判断蓝球
        int blueNumber=userInputNumber[userInputNumber.length-1];
        if(blueNumber==arr[arr.length-1]) {
            blueCount++;
        }
        System.out.println("红球中奖"+redCount+"个"+"   "+"蓝球中奖"+blueCount+"个");
        if(redCount==6&&blueCount==1) {
            System.out.println("恭喜您中双色球一等奖,获得奖金1000w");
        }else if(redCount==6&&blueCount==0) {
            System.out.println("恭喜您中双色球二等奖,获得奖金500w");
        }
        else if(redCount==5&&blueCount==1) {
            System.out.println("恭喜您中双色球三等奖,获得奖金3000");
        }
        else if(redCount==5&&blueCount==0||redCount==4&&blueCount==1) {
            System.out.println("恭喜您中双色球四等奖,获得奖金200");
        }
        else if(redCount==4&&blueCount==0||redCount==3&&blueCount==1) {
            System.out.println("恭喜您中双色球五等奖,获得奖金10");

        }
        else if(redCount==1&&blueCount==1||redCount==1&&blueCount==1||redCount==0&&blueCount==1) {
            System.out.println("恭喜您中双色球六等奖,获得奖金5");
        }else{
            System.out.println("很遗憾,您没中奖,谢谢您的参与");
        }



    }
    //创建一个方法用于生成中奖号码

    public static int[]createNumber(){
        int[]arr=new int[7];//创建数组,接受中奖号码
        Random r = new Random();
        for(int i=0;i<6;){
            int redNumber=r.nextInt(33)+1;//随机生成6个红球且不重复
            if(!method(arr,redNumber)){
                arr[i]=redNumber;
                i++;
            }int blueNumber=r.nextInt(16)+1;
            arr[arr.length-1]=blueNumber;
        }return arr;


    }
    //创建一个方法,用于判断生成的红球是否一样
    public static boolean method(int[]arr,int number){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==number){
                return true;
            }
        }
        return false;
    }
    //写个方法,您购买的双色球号码
    public  static int[] userInputNumber(){
        int[] Arr=new int[7];//创建数组用于存储用户购买的双色球号码
        //6红1蓝 红球不重复
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < 6; ) {
            System.out.println("请输入第"+(i+1)+"个红号码");
            int redNumber=sc.nextInt();//要判断是否在1-33,和是否重复
            if(redNumber>=1&&redNumber<=33){
                if(!method(Arr,redNumber)){
                    Arr[i]=redNumber;
                    i++;
                }else{
                    System.out.println("您输入的号码重复了,请重新输入第"+(i+1)+"个号码");
                }
            }else{
                System.out.println("红球号码超出范围了,或已存在");
            }
        }System.out.println("请输入蓝球号码");
        while (true) {
            int blueNumber=sc.nextInt();
            if(blueNumber>=1&&blueNumber<=16){Arr[6]=blueNumber;break;}
            else{
                System.out.println("输入的蓝球号码超出范围了,请重新输入");
            }
        }
        return Arr;
    }
}
