package 多线程;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/*
* 五个人抢红包(自己写的)
*知识点32是带着写的
* */
class RedEnvelope {
    private List<Integer> redPackets;
    private final Lock lock = new ReentrantLock();

    public RedEnvelope() {
        // 假设总金额为 100 元，分成 3 个随机金额的红包
        redPackets = new ArrayList<>();
        redPackets.add(30);
        redPackets.add(40);
        redPackets.add(30);
        Collections.shuffle(redPackets); // 打乱顺序
    }

    public Integer grabRedPacket() {
        lock.lock(); // 加锁保证线程安全
        try {
            if (!redPackets.isEmpty()) {
                return redPackets.remove(0);
            }
            return null; // 没有红包了
        } finally {
            lock.unlock(); // 释放锁
        }
    }
}

class Person extends Thread {
    private String name;
    private RedEnvelope redEnvelope;

    public Person(String name, RedEnvelope redEnvelope) {
        this.name = name;
        this.redEnvelope = redEnvelope;
    }

    @Override
    public void run() {
        Integer amount = redEnvelope.grabRedPacket();
        if (amount != null) {
            System.out.println(name + " 抢到了 " + amount + " 元");
        } else {
            System.out.println(name + " 没抢到");
        }
    }
}

public class 知识点29 {
    public static void main(String[] args) {
        RedEnvelope redEnvelope = new RedEnvelope();

        // 创建 5 个人（线程）去抢红包
        Person p1 = new Person("张三", redEnvelope);
        Person p2 = new Person("李四", redEnvelope);
        Person p3 = new Person("王五", redEnvelope);
        Person p4 = new Person("赵六", redEnvelope);
        Person p5 = new Person("孙七", redEnvelope);

        p1.start();
        p2.start();
        p3.start();
        p4.start();
        p5.start();
    }
}
