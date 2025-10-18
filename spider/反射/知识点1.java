package 反射;

public class 知识点1 {
    public static void main(String[] args) throws ClassNotFoundException {
        //什么是反射? 反射就是运行对类的成员变量成员方法和构造方法的信息进行编程访问
        //反射可以获取到类里面所有信息 扒的干干净净的

        //获取class对象的三种方式
        //class.forName("全类名")
        //类名.class
        //对象.getClass();

        //第一种方式(最常用)
        //全类名:包名+类名
        Class aClass = Class.forName("反射.xcnioan");
        System.out.println(aClass);

        //第二种方式(一般是当参数用 例如锁对象)
        Class<xcnioan> bClass = xcnioan.class;
        System.out.println(bClass);

        //第三种方式(我们已经有了这个类对象时才可以使用)
        xcnioan x = new xcnioan();
        Class<? extends xcnioan> cClass = x.getClass();
        System.out.println(cClass);

        System.out.println(aClass==bClass);
        System.out.println(aClass==cClass);


    }
}
//写个类用来反射哈哈
class xcnioan{
    private String name;
    private int age;

    public xcnioan() {
    }

    public xcnioan(String name, int age) {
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
        return "xcnioan{name = " + name + ", age = " + age + "}";
    }
}