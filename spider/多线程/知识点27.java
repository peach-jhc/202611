package 多线程;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点27 {
    public static void main(String[] args) {
/*有100个礼物,两个人同时送出,但是当剩下的礼物小于10份的时候就不送*/
        people p1 = new people();
        people p2 = new people();
        p1.setName("吉航程");
        p2.setName("冯国梅");
        p1.start();
        p2.start();




    }
}class people extends Thread {
    static Lock lock=new ReentrantLock();
    static int gift=100;
    @Override

    public void run() {
        while(true)
        {
            //关锁
            lock.lock();
           try{
               if(gift<10){
                   System.out.println("剩下的礼物小于10份不送了,剩余"+gift+"个礼物");
                   break;
               }else{
                   gift--;
                   int x=100-gift;
                   System.out.println(Thread.currentThread().getName()+"正在送出第"+x+"个礼物"+"剩余"+gift+"个礼物");

               }
           }finally {
               //开锁
               lock.unlock();
           }
        }

    }
}
