package 反射;

import org.apache.commons.io.output.CloseShieldOutputStream;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

public class 知识点4 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        //Method类:成员方法的对象
        //getMethods():获取所有公共方法对象的数组且返回,包括继承的
        //getDeclaredMethods():返回所有成员方法对象的数组,不包括继承的
        //getMethod():返回单个公共成员方法对象
        //getDeclaredMethod():返回单个成员方法对象
        System.out.println("=========");
        //1.获取字节码文件对象
        Class<?> cClass = Class.forName("反射.nana");
        //2.获取里面所有方法(包含父类)
        Method[] methods = cClass.getMethods();
        for (Method method : methods) {
            System.out.println(method);
        }
        System.out.println("=========");
        Method[] declaredMethods = cClass.getDeclaredMethods();//不包含父类 但是可以获取本类所有方法包括私有
        for (Method method : declaredMethods) {
            System.out.println(method);
        }
        System.out.println("=========");
        Method kou = cClass.getDeclaredMethod("kou", String.class);//获取指定单一方法
        System.out.println(kou);
        System.out.println("=========");
        //获取方法修饰符哈哈
        int modifiers = kou.getModifiers();
        System.out.println(modifiers);//2私有
        //获取方法的名字
        String name = kou.getName();
        System.out.println(name);
        System.out.println("=========");
        //获取方法形参
        Parameter[] parameters = kou.getParameters();
        for (Parameter parameter : parameters) {
            System.out.println(parameter);
        }
        //获取方法抛出的异常
        Class<?>[] exceptionTypes = kou.getExceptionTypes();
        for (Class<?> exceptionType : exceptionTypes) {
            System.out.println(exceptionType);
        }
        System.out.println("============================");
        //方法的运行
        nana nana=new nana();
        //参数1表示方法的调用者
        //参数2标识调用方法的时候传递的实际参数
        kou.setAccessible(true);
        Object O = kou.invoke(nana, "娜娜");
        System.out.println(O);

    }
}
class nana{
    String name;
    int age;

    public nana() {
    }

    public nana(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void gaocao(){
        System.out.println("高草了!");
    }
    private String kou(String name) throws ClassNotFoundException {
        System.out.println(name+"kou鸡巴");
    return "精子";}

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
        return "nana{name = " + name + ", age = " + age + "}";
    }
}
