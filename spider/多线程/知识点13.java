package 多线程;

public class 知识点13 {
    public static void main(String[] args) throws InterruptedException {
        //p.join插入线程 比如该先x再main线程(了解)
        //这样插入了就可以先main再x线程
        p p = new p();
        p.setName("X");
        p.start();

        p.join();
        //把p插入到现在线程之前
        //无论怎么运行都是先运行完毕X线程
        //下面的代码执行在main线程的
        for (int i = 0; i <= 30; i++) {
            System.out.println("main"+i);
        }
    }
}

class p extends Thread{
    @Override
    public void run() {
        for (int i = 0; i <= 30; i++) {
            System.out.println(Thread.currentThread().getName()+i);
        }
    }
}