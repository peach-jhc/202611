package 多线程;

public class 知识点17 {
    public static void main(String[] args) {
        /*如果你要把一个方法所有的代码锁起来
        那就直接把synchronized关键字加在修饰符号后面
        特点:锁住方法所有的代码
        特点:锁对象不能自己指定
        如果是非静态方法 锁对象就是this
        如果是静态方法  所对象就是当前类的字节码文件
        */

        /*用同步方法完成上个电影院卖票代码
        如果你不知道什么时候写同步方法 就写同步代码块
        然后把代码块抽取成方法就行 but 这样做了为什么要抽取?无聊
        * */
        window window = new window();
        Thread T1 = new Thread(window,"窗口1");
        Thread T2 = new Thread(window,"窗口2");
        Thread T3 = new Thread(window,"窗口3");
        T1.start();
        T2.start();
        T3.start();


        /*StringBuilder和StringBuffer成员方法一模一样
        但是底层StringBuffer都是同步方法 而StringBuilder不是
        所有StringBuilder线程不安全 StringBuffer线程安全
        如何选? 如果你的程序是单线程不用考虑多线就无脑选StringBuilder

         *
        * */


    }
}
class window implements Runnable{
    int ticket=1;
    @Override
    public void run() {
        while(true){

                if (method()) break;


        }
    }
    //非静态的锁对象是this
    private synchronized boolean method() {
        if(ticket<=100){
            System.out.println(Thread.currentThread().getName()+"在卖第"+ticket+"张票");
            ticket++;
        }else {
            return true;
        }
        return false;
    }
}
