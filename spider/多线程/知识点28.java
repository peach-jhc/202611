package 多线程;

import org.apache.commons.io.output.CloseShieldOutputStream;

import javax.xml.transform.Source;
import java.util.ArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点28 {
    public static void main(String[] args) {
        /*同时开启两个线程,共同获取1-100之间所有数字*/
        /*要求:将输出所有的奇数*/
        getOdd g1 = new getOdd();
        getOdd g2 = new getOdd();
        g1.setName("吉航程");
        g2.setName("fgm");
        g1.start();
        g2.start();

    }
}
class getOdd extends Thread{


    static Object obj=new Object();

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            synchronized (obj) {
                if(i%2!=0){
                    System.out.println(Thread.currentThread().getName()+"添加了"+i);
                }
            }
        }

    }
}