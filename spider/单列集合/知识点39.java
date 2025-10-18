package 单列集合;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class 知识点39 {
    public static void main(String[] args) {
        /*
         利用HashSet去重
         创建一个存储学生对象的集合,存储多个学生
         使用程序实现控制台遍历集合 但是如果是一样的成员变量我就认为是同一个学生 只能出现一次
        * */
        xxs x1=new xxs(1,"吉航程",23);
        xxs x2=new xxs(2,"吉航程",23);
        xxs x3=new xxs(3,"吉航程",23);
        xxs x4=new xxs(4,"吉航程",23);
        xxs x5=new xxs(1,"吉航程",23);
        Set<xxs> hashSet1=new HashSet<>();
        HashSet<xxs> hashSet=new HashSet<>();
        System.out.println(hashSet.add(x1));
        System.out.println(hashSet.add(x2));
        System.out.println(hashSet.add(x3));
        System.out.println(hashSet.add(x4));
        System.out.println(hashSet.add(x5));
        Iterator<xxs> iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            xxs xxs = iterator.next();
            System.out.println(xxs);
        }


    }
}

class xxs implements Comparable<xxs>{
private int id;
private String name;
private int age;

    public xxs() {
    }

    public xxs(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * 设置
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        xxs xxs = (xxs) o;
        return id == xxs.id && age == xxs.age && Objects.equals(name, xxs.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age);
    }

    public String toString() {
        return "xxs{id = " + id + ", name = " + name + ", age = " + age + "}";
    }

    @Override
    public int compareTo(xxs o) {
        //指定排序规则
        //只看学号 升序的排列
        System.out.println("------------");
        System.out.println("this"+this);System.out.println("o"+o);


        return this.id-o.id;
        //返回值负数:当前要存入的数据小的 存左边
        //返回值正数:当前要存入的数据大的 存右边
        //返回值0:当前要存入的数据已经存在 不存

    }
}