package 多线程;

public class 知识点12 {
    public static void main(String[] args) {
        //Thread.yield出让线程(了解)
        x x = new x();
        x y = new x();
        x.setName("x");
        y.setName("y");
        x.start();
        y.start();
    }
}
class x extends Thread{
    @Override
    public void run() {
        for (int i = 0; i <= 300000; i++) {
            Thread.yield();//出让线程 让两个线程分布稍微均匀点而已
            System.out.println(Thread.currentThread().getName()+i);
        }
    }
}