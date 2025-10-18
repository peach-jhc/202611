package 多线程;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class 知识点24 {
    public static void main(String[] args) {
        /*需求:利用阻塞队列的方式去完成生产者和消费者(等待唤醒机制)的代码*/
        //生产者和消费者必须使用同一个阻塞队列



        //创建阻塞队列

            ArrayBlockingQueue<String> queen=new ArrayBlockingQueue<>(1);

        cookie c=new cookie(queen);
        food f=new food(queen);
        c.start();
        f.start();
        //打印连续不影响结果 因为打印语句不在锁范围内
        //因为只有put和take的值或者相关代码自带锁
        //不会对数据安全产生影响的

    }
}
class cookie extends Thread {
    ArrayBlockingQueue<String> queen;
    cookie(ArrayBlockingQueue<String> queen) {
        this.queen = queen;
    }
        @Override
    public void run() {
while(true){
    //厨师不断的往阻塞队列里放面条
    try {
        queen.put("面条");
        System.out.println("厨师放了一碗面条");
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }//put方法底层自带锁,不需要额外手写锁

}
    }
}
class food extends Thread {
    ArrayBlockingQueue<String> queen;

    public food(ArrayBlockingQueue<String> queen) {
        this.queen = queen;
    }

    @Override
    public void run() {

        while(true){
            //不断的从阻塞队列里面拿数据
            String food= null;
            try {
                food = queen.take();
                System.out.println(food);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }//take底层也是自带锁


        }
    }
}