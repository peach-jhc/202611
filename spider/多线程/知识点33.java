package 多线程;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点33 {
    public static void main(String[] args) {
        //知识点30用了封装思想 所以很复杂
        //接下来是没有利用封装思想的写法

        //创建集合 添加奖池的数据
        ArrayList<Integer> list = new ArrayList<Integer>();
        Collections.addAll(list,1000000,2000000,3000000,9999999,88888888,99999999);
        //创建奖箱
        CJ C1=new CJ(list);
        CJ C2=new CJ(list);

        C1.start();
        C2.start();
    }
}
class CJ extends Thread{
    //定义集合不给值
    private final ArrayList<Integer> list;
    //构造方法需要传递集合
    public CJ(ArrayList<Integer> list) {
        this.list=list;
    }
    //重写run方法
    @Override
    public void run() {
        while(true){
            //同步代码块
            synchronized (CJ.class)
            {
                if(list.size()==0){
                    //共享数据到头了
                    break;
                }else {
                    //共享数据没到头的
                    //执行抽奖代码逻辑
                    Collections.sort(list);//打乱集合
                    int x=list.remove(0);//删除索引0且获得这个值
                    System.out.println(getName()+"抽到了"+x+"美元");
                }
            }
            //谁抢到了抽了一次就睡10ms,让执行权更均匀
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
