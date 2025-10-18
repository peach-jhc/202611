package 练习题;

import java.util.Random;

public class 综合练习题3 {
    public static void main(String[] args) {
        //需求:
        //定义方法实现随机产生一个5位数验证码
        //长度5
        ///前四位大写英文或小写
        //最后一位是数字




        //分析:
        //随机
        //方法:如果以后要把一堆没规律的数据中随机抽取
        //可以把它们放在一个数组里面,在随机抽取一个索引

        //1.把大写小写放入数组,随机抽取四个
        //2.在随机抽取一个数字0-9
        //3.拼接在一起


        char[]chs=new char[52];
        for (int i = 0; i < chs.length; i++) {
            // ASCII表
            if(i<=25)  {
                ///添加小写字母
                //a97
                chs[i]=(char)(97+i);
            }else{
                //添加大写字母
                //A65
                chs[i]=(char)(65+i-26);

            }
        }
        //定义一个字符串变量.用来记录最终结果
        String result="";

        //2.随机抽取4次
        //随机抽取数组中的索引
        Random r=new Random();
        //0-51是索引范围
        for (int i = 0; i < 4; i++) {
            int randomIndex=r.nextInt(chs.length);
            //利用随机索引来获取对应的元素
           // System.out.print(chs[randomIndex]);
            result+=chs[randomIndex];

        }
        //System.out.println(result);
        //随机一个数字0-9
        int umber=r.nextInt(10);
        //把密码拼接一起
        String result1=result+umber;
        //打印最终结果了
        System.out.println(result1);







    }
}
