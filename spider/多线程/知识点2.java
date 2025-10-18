package 多线程;

public class 知识点2 {
    public static void main(String[] args) {
        /*
        * 多线程的启动方式第一种
        * 1.自己定义一个类继承Thread
        * 2.重写run方法
        * 3.创建子类,启动多线程就行了
        *
        *
        *
        * */
        MYThread T1=new MYThread();
        MYThread T2=new MYThread();
        T1.setName("线程1");
        T2.setName("线程2");
        T1.start();
        T2.start();
    }
}
class MYThread extends Thread {
    @Override
    public void run() {

        //书写这个类线程要做的事情
        for (int i = 0; i < 100; i++) {
            System.out.println(this.getName()+"吉航程有大鸡巴");
        }
    }
}
