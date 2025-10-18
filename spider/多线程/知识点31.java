package 多线程;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class 知识点31 {
    //这是自己写的 知识点34是带着写
    public static void main(String[] args) throws InterruptedException {
        // 创建奖池对象
        Lotteryy lottery = new Lotteryy();

        // 创建两个抽奖箱线程，传递奖池对象
        Boxx b1 = new Boxx("奖箱1", lottery);
        Boxx b2 = new Boxx("奖箱2", lottery);  // 修改为 "奖箱2"

        b1.start();
        b2.start();

        // 等待线程执行完成
        b1.join();
        b2.join();

        // 打印结果
        b1.printResult();
        b2.printResult();
    }
}

// 创建奖池类表示奖池
class Lotteryy {
    // 创建锁
    private static Lock lock = new ReentrantLock();
    // 创建管理奖池的集合
    private ArrayList<Integer> list;

    // 添加奖金
    public Lotteryy() {
        list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(1000);
        list.add(10000);
        list.add(1000000);
        list.add(108000);
        list.add(1000000000);
        list.add(1099999);
        list.add(16666660);
        list.add(999999910);
        list.add(1077777);
        Collections.shuffle(list); // 打乱顺序
    }

    // 抢红包的方法
    public Integer grabRedPacket() {
        lock.lock(); // 加锁保证线程安全
        try {
            if (!list.isEmpty()) {
                return list.remove(0);
            }
            return null; // 没有奖金了
        } finally {
            lock.unlock(); // 释放锁
        }
    }
}

// 创建抽奖箱类
class Boxx extends Thread {
    private String name;
    private Lotteryy lottery;  // 奖池对象
    private List<Integer> prizes; // 存储抽到的奖项
    private int count = 0; // 记录抽取次数

    // 构造方法，传递线程名称和奖池对象
    public Boxx(String name, Lotteryy lottery) {
        super(name); // 设置线程名称
        this.name = name;
        this.lottery = lottery;
        this.prizes = new ArrayList<>();
    }

    // 线程执行的任务
    @Override
    public void run() {
        while (true) {
            Integer x = lottery.grabRedPacket();
            if (x != null) {
                prizes.add(x); // 存储奖项
                count++; // 每抽一次就 +1
            } else {
                break; // 没奖了退出循环
            }
        }
    }

    // 统一打印抽奖结果
    public void printResult() {
        if (prizes.isEmpty()) {
            System.out.println(name + " 没有抽到任何奖项！");
            return;
        }
        int total = prizes.stream().mapToInt(Integer::intValue).sum(); // 计算总金额
        int maxPrize = Collections.max(prizes); // 计算最大值
        System.out.println(name + " 共抽了 " + count + " 次，抽到的奖项：" + prizes);
        System.out.println(name + " 最高奖项为 " + maxPrize + " 美元，总计金额 " + total + " 美元");
    }
}
