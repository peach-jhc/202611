package 多线程;

public class 知识点21 {
    public static void main(String[] args) {
           //消费者和生产者
           //消费者                    生产者
        //判断是否有食物             判断是否有食物
        //没有就等待                  有就等待
        //有就吃                     没有做
        //吃完唤醒厨师               做好唤醒消费者

        //void wait():让当前线程等待,直到被其他线程唤醒
        //void notify():随机唤醒某个线程
        //void notifyAll:唤醒所有线程
    }
}
