package 多线程;

public class 知识点5 {
    public static void main(String[] args) {
        /*
        * 第一种:继承Thread
        * 好处:编程简单,可以直接使用Thread里面的方法
        * 坏处:可扩展性差,Java是单继承,就不可以继承其他类了
        *
        * 第二种:实现Runnable接口
        * 好处:可扩展性强,实现了这个接口还可以继承其他类
        * 坏处:编程复杂,而且不能直接使用Thread类的方法
        *
        * 第三种:实现Callable接口
        * 和第二种差不多,但是比第二种好的是可以获取返回值
        * */
    }
}
