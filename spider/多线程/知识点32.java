package 多线程;

import java.util.Random;

public class 知识点32 {
    public static void main(String[] args) {
        /*模拟抢红包 五个人 */
        //创建五个线程的对象模拟抢红包
        A A1 = new A();
        A A2 = new A();
        A A3 = new A();
        A A4 = new A();
        A A5 = new A();
        A1.setName("陈注");
        A2.setName("王凡");
        A3.setName("冯国梅");
        A4.setName("陈祉言");
        A5.setName("齐帅");
        A1.start();
        A2.start();
        A3.start();
        A4.start();
        A5.start();

    }
}
class A extends Thread{
    //共享数据
    static double money=100;//红包总共100元
    static  int count=3;//三个红包
    //最小中奖金额
    static final double MIN=0.01;

    @Override
    public void run() {
        //同步代码块
        synchronized (A.class) {
            if(count==0){
                //判断共享数据是否到末尾(到了)
                System.out.println(getName()+"没有抢到红包");
            }
            else{
                //判断共享数据是否到末尾(没到)
                double  prize;//表示中奖金额
                if(count==1){
                    //最后一个红包,剩好多钱都是她的
                    prize=money;
                }else{
                    //第一个和第二个红包
                    Random random=new Random();
                    //第一个和第二个最大值和最小值有限制
                    //最大99.98 最小0.01
                    double vaule=money-(count-1)*MIN;
                    prize=random.nextDouble(vaule);//vaule范围包含0不包含99.98
                    if(prize<MIN){
                        prize=MIN;
                    }
                }
                //在money中去掉当前中奖金额
                money=money-prize;
                //红包个数-1
                count--;
                //打印中奖信息
                System.out.println(getName()+"抢到了"+prize+"美元");

            }
        }
    }
}