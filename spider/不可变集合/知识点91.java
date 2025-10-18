package 不可变集合;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class 知识点91 {
    public static void main(String[] args) {
        /*方法引用综合小练习
         * 需求:创建集合,添加学生.属性:name age
         * 只获取姓名且放入数组里面
         *
         * */

        uu u1 = new uu("吉航程",23);
        uu u2 = new uu("冯国梅",23);
        ArrayList<uu> list=new ArrayList<>();
        list.add(u1);
        list.add(u2);
        String[] array = list.stream().map(new 知识点91()::method).toArray(String[]::new);
        System.out.println(Arrays.toString(array));


    }
    public String method(uu x){
        String y=x.getName();
        return y;
    }
}
class  uu{
    private String name;
    private int age;

    public uu() {
    }

    public uu(String name, int age) {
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
        return "uu{name = " + name + ", age = " + age + "}";
    }
}
