package 单列集合;

import java.util.ArrayList;
import java.util.Collection;

public class 知识点14 {
    public static void main(String[] args) {
        //创建集合
        Collection<student> coll = new ArrayList<student>();
        //创建学生对象
        student stu1=new student("吉航程",23);
        student stu2=new student("吉航程",20);
        student stu3=new student("吉航程",24);
        //添加学生对象
        coll.add(stu1);
        coll.add(stu2);
        coll.add(stu3);
        //判断集合里是否包含stu4
        student stu4=new student("吉航程",24) ;
        System.out.println(coll.contains(stu4));//false 因为用equals判断看的地址值
        //我现在判断不关心地址值,我只关心属性值是否一样
        //只需要在Javabean中重写equals方法就行了
        //直接召唤 然后选择快捷重写
    }
}
class student{
     private String name;
    private int age;

    public student() {
    }

    public student(String name, int age) {
        this.name = name;
        this.age = age;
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

    public String toString() {
        return "student{name = " + name + ", age = " + age + "}";
    }
}