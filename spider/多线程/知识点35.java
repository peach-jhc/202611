package 多线程;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class 知识点35 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //在上个代码要要求上 再加一个Max奖金由XX产生
        //思考?我不知道谁先运行完毕 我也不知道谁抽走了最大奖 但是我只要获取两个奖箱的MAX 就可以判定了
        //我可以把获得两个箱子的集合看做 返回值  而线程的第三种创建方式刚好可以满足

        //创建集合
        ArrayList<Integer> list = new ArrayList<Integer>();
        Collections.addAll(list,1000000,2000000,3000000,9999999,88888888,99999999);
        //创建本类对象
        C c = new C(list);
        //创建多线程运行结果管理者对象,传入本类对象
        //管理线程1
        FutureTask<Integer> futureTask1 = new FutureTask<Integer>(c);
        //管理线程2
        FutureTask<Integer> futureTask2 = new FutureTask<Integer>(c);

        //创建线程对象,管理者对象
        Thread thread1 = new Thread(futureTask1);//线程1
        Thread thread2 = new Thread(futureTask2);//线程2
        thread1.start();
        thread2.start();

        //获取线程运行结果
      int Max1=futureTask1.get();
      int Max2=futureTask2.get();
      System.out.println(Max1);
      System.out.println(Max2);



    }
}
class C implements Callable<Integer> {
     ArrayList<Integer> list ;


    public C(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public Integer call() throws Exception {
ArrayList<Integer> boxlist=new ArrayList<>();
        while (true) {
            synchronized (C.class) {
                if (list.size() == 0) {
                    System.out.println(Thread.currentThread().getName() + boxlist);
                    break;
                } else {
                    Collections.shuffle(list);
                    int x = list.remove(0);
                   boxlist.add(x);
                }
            }

                Thread.sleep(10);

        }
        //获取集合最大值且返回
        if(boxlist.size()==0){
            //没抽到奖返回null
            return  null;
        }else{
            //抽到奖返回最大值
            int max=Collections.max(boxlist);
            return  max;

        }


    }}