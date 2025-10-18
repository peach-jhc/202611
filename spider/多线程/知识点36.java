package 多线程;

public class 知识点36 {
    public static void main(String[] args) {
        //线程池:
        //理解:创建一个线程池,提交任务的时候,线程池会创建新的线程对线
        //当任务完成,线程归还给池子,下次再次提交任务的时候不需要创建新的线程
        //直接复用线程池已有的线程如此反复
        //but,如果提交任务的时候线程池没有空闲线程,线程池也达到创建线程上限无法创建线程
        //这个时候任务就只能等待

        //Executors:线程池的工具类
        //newCachedThreadPool():创建一个没有上限的线程池(int型最大值)
        //newFixedThreadPool(int nThreads):创建有上限的线程池


    }
}
