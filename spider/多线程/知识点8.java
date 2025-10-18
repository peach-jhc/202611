package 多线程;

public class 知识点8 {
    public static void main(String[] args) throws InterruptedException {
        /*
         * static Thread currentThread():获取当前线程对象
         * static sleep(long time):让线程指定休眠时间*/

        //static Thread currentThread():获取当前线程对象
        //细节:当JVM启动,虚拟机会自动启用多条线程
        //其中有一条就是叫main线程,他的作用是调用main方法
        //其中main方法里面的代码
        //所以哥们以前写的所有函数都是运行在main中
        Thread thread = Thread.currentThread();
        System.out.println(thread.getName());//main

       /// static sleep(long time):让线程指定休眠时间
        //细节:那条线程执行到这个方法,就会在这里休眠
        //休眠时间和参数有关,单位是毫秒
        //时间到了就会继续自动执行下面的程序代码
        System.out.println(111);
        Thread.sleep(5000);
        System.out.println(thread.getName());
    }
}
