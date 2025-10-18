package 内部类.成员内部类.匿名内部类很重要哦;

public class Test {
    //编写匿名内部类
    public static void main(String[] args) {
        new Swim(){
            @Override
            public void swim() {
                System.out.println("重写了swim方法");
            }
        };//这一坨是对象(实现关系)
        new Animal(){

            @Override
            public void eat() {
                System.out.println("重写了eat方法");
            }
        };//这一坨也是对象(继承关系)
        //{
        // @Override
        //            public void eat() {
        //                System.out.println("重写了eat方法");
        //            }这才是没名字的 内部类!

        //匿名内部类和前面的 Animal 或者 Swim要么是继承关系 要么是实现关系 取决于Animal 和 Swim是类还是接口
        //继承或者实现都要在自己类中重写抽象方法

        //使用场景如下:
        //在测试类中调用method方法
        //以前的方式是自己写一个子类继承Animal
        //在创建子类对象传递method方法 我创建个dog类演示

        dog d=new dog();
        d.eat();//运行结果:dog eat BAB
        method(d);//运行结果:dog eat BAB
        //method参数是动物 才能调用 dog继承了Animal才可以调用
        //method又调用的Animal的方法
        //为什么直接创建Animal对象?因为它是抽象类 要重写方法

        //如果够只需要用一次 那么也要创建对象 这个时候匿名内部类就可以帮助你
        method(
                new Animal(){
                    @Override
                    public void eat() {
                        System.out.println("狗吃龟头");
                    }
                }
        );//意思就是把这一坨没名字的对象当成参数传递给方法method
        //这个类创建的对象又是匿名的类 匿名的类又是继承的Animal的类
        //所以这个整体就是Animal的子类对象
        //当你传递 Animal a=子类对象(多态) 编译看左边 运行看右边
        //看Animal里面有不有eat()方法 有的话 运行看右边就是重写的这个eat()方法

    }
    public static void method(Animal a) {
        a.eat();
    }
}
