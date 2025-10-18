package 内部类.成员内部类.匿名内部类很重要哦;

public class 烧脑壳的扩展点 {
    public static void main(String[] args) {
        Swim A = new Swim() {
            @Override
            public void swim() {
                System.out.println("重写之后的游泳方法");
            }
        };
        //这个整体是个对象,这个对象是通过后面这个没名字的类创建出来的,这个没名字的类又是实现了
        //Swim的接口,所以这个整体可以理解成 Swim接口的实现类的对象
        //所以这一坨把他当一个A 一个B的对象用就好了
        //可以 Swim A = new Swim()
        //也可以调用它本类的方法
        A.swim();//或者那一大坨后面.Swim一样的 但是遵守编译看左边运行看右边原则!!!

    }
}
