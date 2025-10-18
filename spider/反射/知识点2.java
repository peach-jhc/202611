package 反射;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;

public class 知识点2 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //Constructor类:构造方法的对象
        //getConstructors():返回所有公共构造方法对象的数组
        //getDeclaredConstructors():返回所有构造方法对象的数组(真正意义上的所有构造方法)
        //getConstructor():返回单个公共构造方法对象
        //getDeclaredConstructor():返回单个构造方法对象

        //1.获取class字节码文件的对象
        Class<?> aClass = Class.forName("反射.chenzhu");
        //2.从字节码里面获取构造方法

        //获取所有公共的构造方法
        Constructor<?>[] cons1 = aClass.getConstructors();
        for (Constructor<?> con : cons1) {
            System.out.println(con);
        }
        System.out.println("========");//间隔符
        //获取所有的构造方法 包括私有的
        Constructor<?>[] cons2 = aClass.getDeclaredConstructors();
        for (Constructor<?> con : cons2) {
            System.out.println(con);
        }
        System.out.println("=========");

        //获取单个的
        Constructor<?> cons3 = aClass.getConstructor();//空参
        System.out.println(cons3);

        Constructor<?> cons4 = aClass.getDeclaredConstructor(String.class);//字符
        System.out.println(cons4);

        Constructor<?> cons5 = aClass.getDeclaredConstructor(String.class, int.class);//字符 整数
        System.out.println(cons5);
        System.out.println("===========");

        int modifiers = cons5.getModifiers();//获取权限修饰符
        System.out.println(modifiers);
        //公共的1 私有的2 还有其他的去问GPT

        int parameterCount = cons5.getParameterCount();//获取参数的个数
        System.out.println(parameterCount);

        Parameter[] parameters = cons5.getParameters();//获取参数类型
        for (Parameter parameter : parameters) {
            System.out.println(parameter);
        }
        System.out.println("===============");
        //暴力反射
        cons5.setAccessible(true);//临时取消权限校验 才可以创建对象 因为老子这个构造方法是私有的
        chenzhu chenzhu = (chenzhu)cons5.newInstance("吉航程", 23);
        System.out.println(chenzhu.getAge());


        //Field类:成员变量的对象
        //Method类:成员方法的对象
    }
}
class chenzhu{
    private String name;
    private int age;

    public chenzhu() {
    }

    public chenzhu(String name, int age) {
        this.name = name;
        this.age = age;
    }
    private chenzhu( int age) {

        this.age = age;
    }
    protected chenzhu(String name) {
        this.name = name;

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
        return "chenzhu{name = " + name + ", age = " + age + "}";
    }
}