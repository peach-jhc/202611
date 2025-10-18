package 多线程;

public class 知识点7 {
    public static void main(String[] args) {
        /*
         * getName():返回线程名字
         * setName():设置线程名字
         */


        //getName():返回线程名字
        //细节:如果没有给线程设置名字,线程也是有默认名字的
        //格式:Thread-X(X是序号,从0开始自增)
        thread1 t1 = new thread1();
        thread1 t2 = new thread1();
        t1.start();//Thread-0
        t2.start();//Thread-1

        //setName():设置线程名字
        //细节:除了这个方式可以设置名字,还可以用Thread类的构造方法
        //但是继承不了构造方法,要手动在本类继承Thread类的构造方法
        thread1 t3 = new thread1();
        t3.setName("setname");//setName设置的名字
        thread1 t4 = new thread1("构造方法");//构造方法设置的名字
        t3.start();
        t4.start();
        //多运行几次你会发现每次结果顺序都不一样
        //这就是因为他们同时交织进行





    }
}
class thread1 extends Thread {
    //手动继承构造方法
    public thread1() {
    }

    public thread1(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(getName());
    }
}
