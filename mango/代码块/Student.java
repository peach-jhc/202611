package 代码块;
//为构造码块做测试
public class Student {
     private String name;
     private int age;
     //构造代码块:写在成员位置的代码块
    //作用:把多个构造方法里面重复的代码抽取出来
    //运行时机:我们在创建本类对象的时候 先支持代码块再执行构造方法
    //渐渐淘汰了 太死板了
    {
        System.out.println("开始创建对象了");
    }
    public Student() {
        System.out.println("空参构造");
    }

    public Student(String name, int age) {
        System.out.println("全参数的构造");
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
        return "Student{name = " + name + ", age = " + age + "}";
    }
}
