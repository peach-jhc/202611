package 多线程;

import java.util.concurrent.*;

public class 知识点39 {

    public static void main(String[] args) {
        /*
         * 创建属于我的线程池
         * ThreadPoolExecutor threadpoolExecutor=new ThreadPoolExecutor
         * 参数1:核心线程数(不能小于0)
         * 参数2:最大线程数(不能小于0&&最大数量>=核心线程数)
         * 参数3:空闲线程最大存活时间(不能小于0)
         * 参数4:单位时间(用TimeUnit指定)
         * 参数5:任务队列(不能为null)
         * 参数6:创建线程工程(不能为null)
         * 参数7:任务的拒绝策略(不能为null)
         * */
        ThreadPoolExecutor threadpoolExecutor=new ThreadPoolExecutor(
                3,
                6,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<Runnable>(3),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );
        //我创建了一个核心线程数为3最大线程数为6,临时线程最大存活时间60 TimeUnit.SECONDS,阻塞队列长度为3
        //后面两个参数记住 一个是创建线程工程 一个是拒绝策略是个匿名内部类
    }

}


