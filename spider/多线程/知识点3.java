package 多线程;

public class 知识点3 {
    public static void main(String[] args) {
        /*
        * 多线程的第二种启动方式
        * 1.自己定义一个类实现Runnable接口
        * 2.重写run方法
        * 3.创建自己类的对象
        * 4.创建一个Thread类的对象,填入自己类的对象,开启线程
        *
        *
        * */
        //1.创建本类对象
        thread t1 = new thread();
        //2.创建Thread对象填入本类对象
        Thread T1 = new Thread(t1);
        Thread T2 = new Thread(t1);

        //3.设置名字
        T1.setName("多线程1");
        T2.setName("多线程2");

        //4.开启线程
        T1.start();
        T2.start();
    }
}
class thread implements Runnable {

    @Override
    public void run() {
        Thread thread = Thread.currentThread();
        for (int i = 0; i < 77; i++) {
            System.out.println(thread.getName()+"吉航程是大帅哥");
        }
    }
}