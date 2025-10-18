package 各种排序;

public class 知识点4 {
    public static void main(String[] args) {

        //1.用匿名内部类去调用下面的方法
        //调用一个方法的时候,如果形参是一个接口,那我们要传递这个接口的实现类对象
        //如果只用一次,可以用匿名内部类去书写

        method(new Swim() {
            @Override
            public void swiming() {
                System.out.println("有用");
            }
        });

        //2.利用Lambda表达式去改写
        method(()->{
            System.out.println("游泳");
        });

    }
    public static void method(Swim s){
        s.swiming();
    }
}
@FunctionalInterface
interface Swim{
    public abstract void swiming();
}