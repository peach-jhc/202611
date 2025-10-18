package 多线程;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点30 {
    public static void main(String[] args) {
 /*我想写一个奖池,有两个抽奖箱共享这些奖池,然后同时抽奖*/
        //自己写的 知识点33是带着写
        //创建奖池对象
        Lottery lottery = new Lottery();
        Box b1=new Box("奖箱1",lottery);
        Box b2=new Box("奖箱2",lottery);
        b1.start();
        b2.start();

    }
}
//创建奖池类表示奖池
class Lottery{
    //创建锁
    private static Lock lock = new ReentrantLock();
    //创建管理奖池的集合
     private  static ArrayList<Integer> list ;
    //添加奖金
   public  Lottery()
   {
       list=new ArrayList<>();
       list.add(10);
       list.add(100);
       list.add(1000);
       list.add(10000);
       list.add(1000000);
       list.add(108000);
       list.add(1000000000);
       list.add(1099999);
       list.add(16666660);
       list.add(999999910);
       list.add(1077777);
       Collections.shuffle(list); // 打乱顺序
   }
    public Integer grabRedPacket() {
        lock.lock(); // 加锁保证线程安全
        try {
            if (!list.isEmpty()) {
                return list.remove(0);
            }
            return null; // 没有奖金了
        } finally {
            lock.unlock(); // 释放锁
        }
    }
}
//创建抽奖箱类
class Box extends Thread{
    private String name;
    private Lottery lottery;

    public Box(String name, Lottery lottery) {
        super(name);
        this.name = name;
        this.lottery = lottery;
    }

    @Override
    public void run() {
        while (true) {
            Integer x=lottery.grabRedPacket();
            if(x!=null){
                System.out.println(Thread.currentThread().getName()+"抽到了"+x+"大奖");
            }else{
                System.out.println("所有奖项都被抽取");
                 break;
            }
        }
    }
}