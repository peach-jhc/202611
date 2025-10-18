package objects;

import java.util.Objects;

public class student implements Cloneable{
    //如果一个接口么理由抽象方法
    //表示这是一个标记接口
    //现在Cloneable表示一旦实现了,那么当前类的对象就可以被克隆
    //如果没实现,那么当前类的对象就不可以被克隆
    private String name;
    private int age;


    public student() {
    }

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name+age;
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
        student student = (student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        //调用父类中的clone方法
        //让Java帮我们克隆一个对象,且把克隆的对象返回出来
        return super.clone();
    }


}
