package 多线程;

public class 知识点22 {
    public static void main(String[] args) {
    /*需求:完成生产者和消费者(等待唤醒机制)的代码*/
        /*实现线程轮流交替执行的效果*/
  Cook cook = new Cook();
  foodie f = new foodie();
  cook.start();
  f.start();

    }
}
class Cook extends Thread{
    @Override
    public void run() {
           while(true){
               synchronized (desk.lock) {
                   if(desk.count == 0){
                       break;
                   }else {
                       if(desk.foodFlag==1){
                           //有就等待
                           try {
                               desk.lock.wait();
                           } catch (InterruptedException e) {
                               throw new RuntimeException(e);
                           }
                       }else {
                           //先计算这是第几碗面条
                           int x=10-desk.count+1;
                           //没有就做
                           System.out.println("厨师正在做第"+x+"碗面条");
                           //做好唤醒吃货线程
                           desk.lock.notifyAll();
                           //修改桌子状态
                           desk.foodFlag=1;
                       }
                   }
               }
           }
    }
}
class foodie extends Thread{
    @Override
    public void run() {
       /*套路
       * 1.循环
       * 2.同步代码块
       * 3.判断共享数据是否到末尾(到,break;)
       * 4.判断共享数据是否到末尾(没到,核心逻辑)
       *
       * */
        while(true){
            synchronized (desk.lock) {
                if(desk.count==0){
                    break;
                }else{
                    //先判断桌子上是否有面条
                    if(desk.foodFlag==0){
                        //没有就等
                        try {
                            desk.lock.wait();//让当前线程和锁绑定
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        // desk.lock. notifyAll();//唤醒这个把锁绑定的所有线程
                    }else {

                        //把吃的总数-1
                        desk.count--;
                        //有就吃
                        System.out.println("吃货在吃面条,还能吃"+desk.count+"碗");
                        //吃完唤醒厨师继续做
                        desk.lock.notifyAll();
                        //修改桌子的状态
                        desk.foodFlag=0;
                    }





                }
            }
        }
    }
}
class desk{
    //如果是0没面条 如果是1有面条
    static int foodFlag=0;
    //总个数
    static int count=10;
    //锁对象
    static Object lock=new Object();
}