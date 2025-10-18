package 多线程;

public class 知识点11 {
    public static void main(String[] args) {
        //final void setDaemon(boolean on):设置为守护线程
        //守护线程就是在非守护线程结束之后 陆陆续续也结束(不一定马上结束)
        女神 ns=new 女神();
        胎神 ts=new 胎神();
        ns.setName("女神");
        ts.setName("胎神");
        ts.setDaemon(true);//胎神设为守护线程
        ts.start();
        ns.start();
        //女神线程结束之后 胎神线程也没存在的必要了



    }
}
class 女神 extends Thread {

    @Override
    public void run() {
        for (int i = 0; i <=10; i++) {
            System.out.println(getName()+i);
        }
    }
}
class 胎神  extends Thread{

    @Override
    public void run() {
        for (int i = 0; i <=100; i++) {
            System.out.println(getName()+i);
        }
    }
}