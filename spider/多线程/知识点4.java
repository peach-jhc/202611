package 多线程;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class 知识点4 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /*
        * 多线程的第三种获取方式
        *   特点:可以获取多线程的运行结果
        * 1.创建本类实现Callable接口
        * 2.重写call(有返回值,表示多线程的运行结果)
        * 3.创建本类对象(表示多线程执行的代码)
        * 4.创建FutureTask对象,填写本类对象(作为管理多线程运行的结果)
        * 5.创建Thread类的对象,填写FutureTask对象,且启动(表示线程)
        *
        * */

        //1.创建本类对象
        callable callable = new callable();
        //2.创建FutureTask对象,填入本类对象
        FutureTask<String> futureTask = new FutureTask<>(callable);
        //3.创建Thread对象,填入FutureTask对象
       Thread T1= new Thread(futureTask);
       T1.start();

       //4.获取返回值
        String string = futureTask.get();
        System.out.println(string);


    }
}
class callable implements Callable<String> {

    @Override
    public String call() throws Exception {
        return "+吉航程是帅哥";
    }
}