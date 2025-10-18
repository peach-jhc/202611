package 多线程;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点19 {
    public static void main(String[] args) {
        //还有一种方法用lock锁对象对代码块实现上锁
        method windows1 = new method();
        method windows2 = new method();
        method windows3 = new method();
        windows1.setName("窗口1");
        windows2.setName("窗口2");
        windows3.setName("窗口3");
        windows1.start();
        windows2.start();
        windows3.start();
    }
}
class method extends  Thread{
    static int ticket=1;
    //创建锁对象
     static Lock lock = new ReentrantLock();
    @Override
    public void run() {
       while(true){
           lock.lock();
        try{
            if(ticket<=100){
                System.out.println(Thread.currentThread().getName()+"出售低"+ticket+"张票");
                ticket++;
            }else{
                break;
            }
        }finally {
            lock.unlock();
        }


       }
    }
}