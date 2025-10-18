package 综合练习题;

import java.sql.SQLOutput;

public class Person {
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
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
        return "Person{name = " + name + ", age = " + age + "}";
    }
   /* public void KeepPetDog(Dog D,String something){

        System.out.println("年纪为"+getAge()+"姓名为"+getName()+"在喂养"+"颜色为"+D.getColour()+"年纪为"+D.getAge()+"的狗在吃--"+something);
        D.eat(something);
    }
    public void KeepPetCat(Cat cat,String something){
        System.out.println("年纪为"+getAge()+"姓名为"+getName()+"在喂养"+"颜色为"+cat.getColour()+"年纪为"+cat.getAge()+"的猫在吃--"+something);
        cat.eat(something);
    } */
    //我想要一个方法可以饲养所有的动物 包括猫 狗 写这些猫的父类
   public void KeepPet(Animal A,String something){
       if(A instanceof Cat C){
           System.out.println("年纪为"+getAge()+"姓名为"+getName()+"在喂养"+"颜色为"+A.getColour()+"年纪为"+A.getAge()+"的猫在吃--"+something);
           A.eat(something);
           ((Cat) A).CatMouse();
       }else if(A instanceof Dog D){
           System.out.println("年纪为"+getAge()+"姓名为"+getName()+"在喂养"+"颜色为"+A.getColour()+"年纪为"+A.getAge()+"的狗在吃--"+something);
           A.eat(something);
           D.LookHome();
       }else{
           System.out.println("没有这种动物!");
       }


   }
}
