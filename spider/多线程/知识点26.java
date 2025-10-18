package 多线程;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点26 {
    public static void main(String[] args) {
        /*一共有1000张电影票,可以在两个窗口售卖,假设每次售卖时间为3000ms
        * 要求:用多线程模拟卖票过程且打印剩余电影票数量*/

        winTow T1 = new winTow();
        winTow T2 = new winTow();
        T1.setName("窗口1");
        T2.setName("窗口2");
        T1.start();
        T2.start();
    }
}
class winTow extends Thread{
    //总有1000张票
    static int tictek=1;
    //创建锁对象
   static Lock lock=new ReentrantLock();
    @Override
    public void run() {
        while(true){
            //锁住
            lock.lock();
try{
    //判断票卖完了没有
    if(tictek==1001){
        //票卖完了
        break;
    }else{
        //票没卖完
        System.out.println(Thread.currentThread().getName()+"正在售卖第"+tictek+"张票");
        tictek++;
        //间隔3000ms
        try {
            Thread.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}finally {
    //开锁
    lock.unlock();
}
        }

    }
}
