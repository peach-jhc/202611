package 多线程;

public class 知识点9 {
    public static void main(String[] args) {
        //知识了解
        /*
        * Java里线程是采用抢占式调度 随机!
        * 最高是1 最低是10 不设置默认就是5
        * 优先级不是绝对的 只是一个概率问题
        *
        * setPriority(int newPriority):设置线程的优先级
        * final int getPriority():获取线程的优先级
        * */
        warm w=new warm();
        Thread T1=new Thread(w,"飞机");
        Thread T2=new Thread(w,"大炮");
        System.out.println(T1.getPriority());//默认是5

        Thread T3=new Thread(w,"飞机");
        Thread T4=new Thread(w,"大炮");
        T3.setPriority(1);
        T4.setPriority(10);
        T3.start();
        T4.start();
        //T3大概率比T4先执行完毕 因为T3的优先级是1 而T4是10

    }
}
class warm implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i <= 100; i++) {
            System.out.println(Thread.currentThread().getName()+i);
        }
    }
}
