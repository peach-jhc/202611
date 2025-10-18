package 练习题;

import java.util.Scanner;

public class 综合练习题6 {
    public static void main(String[] args) {
        //比赛,6个评委打分,0-100之间的整数
        //最终得分=总-max-min    /4


        //分析:尽量用方法去完成下面的问题就行

        //1.定义一个数组,存储6个评委的打分
        int[]scoreArr=getscores();
        for (int i = 0; i < scoreArr.length; i++) {
            System.out.print("六位评委打分分别为"+scoreArr[i]+"  ");
        }
        //2.求数组中最大值
        int max=getMaxScore( scoreArr);
        //3.求数组中最小值
        int min=getMinScore( scoreArr);
        //4.求出数组的总分值
        int sum=getsum(scoreArr);
        //5.求出最终得分值
        double avg=(double)(sum-min-max)/(scoreArr.length-2);
        System.out.println("选手的最终得分为"+avg);


    }
    public static int[] getscores(){

        int[] scores = new int[6];//定义数组
        Scanner sc = new Scanner(System.in);//键盘录入分数0-100

        for (int i = 0; i < scores.length; ) {
            System.out.println("请评委打分 ");
            int score=sc.nextInt();
            if (score <=100&&score >=0) {
                scores[i]=score;i++;
            }else{
                System.out.println("成绩超出了范围,继续录入当前的i为:"+i);
            }

        }



        return scores;
    }
public static int getMaxScore( int[]scoreArr) {
        int max = scoreArr[0];
        for (int i = 1; i < scoreArr.length; i++) {
            if (scoreArr[i] > max) {
                max = scoreArr[i];
            }
        }return max;
        //求数组的最大值
}
    public static int getMinScore( int[]scoreArr) {
        int min = scoreArr[0];
        for (int i = 1; i < scoreArr.length; i++) {
            if (scoreArr[i] < min) {
                min = scoreArr[i];
            }
        }return min;
    }
    public static int getsum(int[]scoreArr){
        int sum=0;
        for (int i = 0; i < scoreArr.length; i++) {
            sum=sum+scoreArr[i];
        }
        return sum;
    }
}//多复习这个段代码 很有用 很不轻松弄完的



