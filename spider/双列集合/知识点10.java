package 双列集合;

import java.util.Comparator;
import java.util.Objects;
import java.util.TreeMap;

public class 知识点10 {
    public static void main(String[] args) {
        //要求:
        //键:学生对象 值:学生籍贯 年纪一样按姓名字母排 同名同姓视为一个人


        TreeMap<X,String> map = new TreeMap<>(new Comparator<X>() {
            @Override
            public int compare(X o1, X o2) {
                int i = o1.getAge() - o2.getAge();
               i= i==0?o1.getName().compareTo(o2.getName()):i;
               return i;
            }
        });
         X x = new X(22,"a");
        X x1 = new X(22,"c");
        X x2 = new X(22,"b");
        map.put(x,"广安");
        map.put(x1,"宜宾");
        map.put(x2,"成都");
        System.out.println(map);


    }
}
class X{

    private int age;
    private String name;


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        X x = (X) o;
        return age == x.age && Objects.equals(name, x.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name);
    }

    public X() {
    }

    public X(int age, String name) {
        this.age = age;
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

    public String toString() {
        return "年纪升序{age = " + age + ", name = " + name + "}";
    }
}
