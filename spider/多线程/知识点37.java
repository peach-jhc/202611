package 多线程;

import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class 知识点37 {
    public static void main(String[] args) {
        //1.创建线程池
        ExecutorService executorService = Executors.newCachedThreadPool();
        //2.提交任务
        executorService.submit(new AA());
        executorService.submit(new AA());
        executorService.submit(new AA());
        executorService.submit(new AA());
        executorService.submit(new AA());
        //3.所有任务执行完成,关闭线程池
        executorService.shutdown();
    }
}
class AA extends Thread{
    @Override
    public void run() {
        for (int i = 0; i <= 100; i++) {
            System.out.println(Thread.currentThread().getName()+"==="+i);
        }
    }
}