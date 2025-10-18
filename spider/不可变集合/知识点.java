package 不可变集合;

public class 知识点 {
    public static void main(String[] args) {
        /*异常:异常就是代表程序出现了问题*/
        //Java.lang.Throwable有两个儿子Error和Exception
        //Error:代表的系统级别出现错误(严重问题),硬件问题 程序员不用管他
        //Exception:代表程序出了问题,这个异常程序员要管

        //RuntimeException:和他的子类都是运行时出现异常,编译阶段不会提醒你
        //编译时异常:编译的时候出现异常且提醒你

        //异常的作用:
        //1.异常可以查询bug的关键信息
        //2.异常可以作为方法内部的一种特殊的返回值,以便通知调用者底层执行情况
        throw new RuntimeException();
        //  throw new RuntimeException();




    }
}
