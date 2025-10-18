package 多线程;

public class 知识点15 {
    public static void main(String[] args) {
        //线程的安全
        /*
        * 一个电影院有100张票,现在有三个窗口卖这100张票
        *
        * */
        windows windows1 = new windows();
        windows windows2 = new windows();
        windows windows3 = new windows();
        windows1.setName("窗口1");
        windows2.setName("窗口2");
        windows3.setName("窗口3");
        //为什么每个窗口都卖了100张? 因为三个线程独立的,每个线程的ticket都是各自的 有三个ticket
        // 解决方式:把ticket变成静态的,只加载一次,只要是这个代码块的ticket只有一个值
        //为什么一张票有可能被多个窗口同时售卖/.? 还有的票是超出范围?
        //因为线程有随机性,ticket只有一个值,有可能执行了ticket++后还没来得及打印,执行权就被抢走了
        //解决方式:把卖票代码锁起来,只有当一个窗口执行完毕了,第二个窗口才能执行,就算抢到了执行权也需要等待


        //细节:synchronized对象必须在循环里面
        //如果在外面,哪个窗口抢到执行权,就进去了 然后while循环要等到卖完票才break;
        //就是一个窗口把票卖完了
        //细节2:如果锁对象不是唯一的 那和没锁差不多
        //当前类的字节码对象也是唯一的



        windows1.start();
        windows2.start();
        windows3.start();
    }
}
class windows extends Thread{
    static int ticket=1;
    static Object obj=new Object();
    //锁对象很随意 但是必须唯一 静态保证唯一
    @Override
    public void run() {
        while (true){
            //同步代码块
            synchronized (windows.class) {

                if(ticket<=10000){

                    System.out.println(getName()+"在卖第"+ticket+"张票");
                    ticket++;
                }else{
                    break;
                }
            }
        }
    }
}