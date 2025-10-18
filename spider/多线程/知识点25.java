package 多线程;

public class 知识点25 {
    public static void main(String[] args) {
        //关于线程的状态还有三个状态
        //wait()等待 不能去抢不能执行 只能等待唤醒
        //阻塞:可以去抢 但是要得到锁解开才能执行
        //sleep()计时等待:不能去抢 不能执行 只能等待计时到

        //运行状态是方便理解我自己定义的 其实只有6中 下面是API文档
        //专业描述的六种状态
        /*
BLOCKED
因等待监视器锁而受阻的线程的线程状态。
NEW
尚未启动的线程的线程状态。
RUNNABLE
可运行线程的线程状态。
TERMINATED
终止线程的线程状态。
TIMED_WAITING
具有指定等待时间的等待线程的线程状态。
WAITING
等待线程的线程状态*/
    }
}
