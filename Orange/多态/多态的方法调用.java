package 多态;
public class 多态的方法调用 {
    public static void main(String[] args) {
        //创建对象(多态方式)
        Animal dog = new Dog();
        //调用成员变量:编译看左边 运行看左边
        /*编译看左边:在javac编译代码的时候 看左边父类有没有这个变量
        如果有编译成功 如果没有编译失败*/
        /*运行看左边:java运行代码的时候 实际获取就是左边成员变量的值*/
        System.out.println("成员"+dog.name);//成员:动物
         /*编译看左边:在javac编译代码的时候 看左边父类有没有这个方法
         如果有编译成功 如果没有编译失败*/
        /*运行看右边:java运行代码的时候实际上运行的子类的方法*/
        dog.show();//方法:狗
        Animal cat = new Cat();
        System.out.println("成员"+cat.name);//成员:动物
        cat.show();//方法:猫
        /*理解:成员就是前面是谁就找谁里面的 方法因为子类重写了 虚方法表把
        父类的方法覆盖了 所以调用就是子类的方法*/
    }
}
class Animal{
    String name="动物";
    public void show(){
        System.out.println("动物");
    }
}
class Dog extends Animal{
    String name="狗";
    @Override
    public void show() {
        System.out.println("狗");
    }
}
class Cat extends Animal{
    String name="猫";
    @Override
    public void show() {
        System.out.println("猫");
    }
}
