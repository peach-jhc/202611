package 单列集合;

import java.util.Objects;

public class 知识点36 {
    public static void main(String[] args) {
        //HashSet:底层采用HashSet表存储数据
        //哈希表是一个对于增删改查性能都比较好的数据结构
        //Hash表JDK8-组成:数组+链表
        //Hash表JDK8+组成:数组+链表+红黑树

        //哈希值:对象的整数表现形式,根据hashCode方法计算出来的int值
        //默认地址值进行计算,一般要重写hashcode方法,利用对象内部的属性值去计算哈希值

        //哈希值特点
        //1:如果没重写,不同对象计算的哈希值不一样(因为地址值唯一)
        //2.重写了hashcode,不同对象属性相同,计算出的哈希值一样(数据一样)
        //3.在小部分情况,不同的属性值或地址值算出来的哈希值可能一样(哈希碰撞)

        xs x1 = new xs("吉航程", 23);
        xs x2 = new xs("吉航程", 23);
        xs x3 = new xs("吉航程", 23);
        xs x4 = new xs("吉航程", 23);
        xs x5 = new xs("吉航程", 23);
       /* System.out.println("如果没重写,不同对象计算的哈希值不一样(因为地址值唯一)");
        System.out.println(x1.hashCode());//11651
        System.out.println(x1.hashCode());//24616
        */
        System.out.println("重写了hashcode,不同对象属性相同,计算出的哈希值一样(数据一样)");
        System.out.println(x1.hashCode());//一样
        System.out.println(x1.hashCode());//一样
        System.out.println("在小部分情况,不同的属性值或地址值算出来的哈希值可能一样(哈希碰撞)");
        System.out.println("abc".hashCode());//96354
        System.out.println("acD".hashCode());//96354哈希碰撞

    }
}

class xs {
    private String name;
    private int age;

    public xs() {
    }

    public xs(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     *
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     *
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        xs xs = (xs) o;
        return age == xs.age && Objects.equals(name, xs.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    public String toString() {
        return "xs{name = " + name + ", age = " + age + "}";
    }
}