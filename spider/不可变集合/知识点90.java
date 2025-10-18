package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;

public class 知识点90 {
    public static void main(String[] args) {
        /*方法引用综合小练习
        * 需求:集合中存储一些字符串,例如:jhc23
        * 收集到family类型的数组当中(使用方法引用去完成)
        * */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"吉航程,23","吉妮妮,1","冯国梅,23");
        family[] array = list.stream().map(family::new).toArray(family[]::new);
        System.out.println(array[0]);


    }
}
class family{
    private String name;
    private int age;

    public family() {
    }

    public family(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public family(String S){
        this.name = S.split(",")[0];
        this.age = Integer.parseInt(S.split(",")[1]);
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
        return "family{name = " + name + ", age = " + age + "}";
    }
}
