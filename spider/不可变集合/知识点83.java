package 不可变集合;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class 知识点83 {
    public static void main(String[] args) {
        //引用构造方法:类名::new
        //目的:创建你这个类的对象

        //集合里面存储姓名和年纪,按要求封装成Student对象且收集在list集合中

        //1.创建集合
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"赵丽颖,35", "杨颖,36", "高圆圆,43", "杨紫,31", "刘诗诗,35", "杨幂,33");
        //2.封装成Student对象且收集在list集合中(老方法)
        List<Girlmx> collect = list.stream().map(new Function<String, Girlmx>() {
            @Override
            public Girlmx apply(String s) {
                String name = s.split(",")[0];
                int age = Integer.parseInt(s.split(",")[1]);
                return new Girlmx(name, age);
            }
        }).collect(Collectors.toList());
        //System.out.println(collect);
        //封装成Student对象且收集在list集合中(方法引用)
        list.stream().map(Girlmx::new).collect(Collectors.toList());
        System.out.println(collect);
    }
}
 class Girlmx{
    private String name;
    private int age;

     public Girlmx() {
     }

     public Girlmx(String name, int age) {
         this.name = name;
         this.age = age;
     }

     public Girlmx(String s) {
         this.name = s.split(",")[0];
         this.age = Integer.parseInt(s.split(",")[1]);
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
         return "Girlmx{name = " + name + ", age = " + age + "}";
     }
 }
