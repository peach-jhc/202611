package final关键字;

public class final知识点 {
    public static void main(String[] args) {
        //final:最终的 不可改变的
        //用来修饰:方法 类 变量
        //方法:final修饰方法 表示这个方法是最终方法 不能被子类重写
        //类:final修饰类  表示这个类是最终类 不能被继承 不能有子类
        //变量:final修饰变量 表示修饰了一个常量 只能定义一次 不能被改变

        //一般final用于规则 不想被人去改变 一般用于源码

        //final修饰基本数据类型 数据值不能发生改变
        final int a=0;//final定义了 只能手动改final后面a的值
        System.out.println( a);
        //final修饰引用数据类型 地址值不能发生改变 但是属性值可以改变的
         final fu F=new fu("jhc");
         F.setName("jihangcheng");//这里没报错哟! 而且可以用
         System.out.println(F.getName());//可以用的哦 是jihangcheng
         //(//可删)F=new fu();//报错了 因为已经new了地址值 不能改变不能new了
         //引用数据类型还有集合啊 数组啊之类的
         /*字符串不可变就是应用了这个     private final byte[] value;
         靠的是private 和 final两个关键字完成的 final让value地址不能改变
         private私有让外界不能获取value地址 字符串也没对vaule提供get()set()方法
        */
        //final修饰引用数据类型 地址值不能发生改变 数据是可以变的


    }
}
class fu{
    public fu() {
    }

     fu(String name) {
        this.name = name;
    }

    public void show(){
        System.out.println("父类的show方法");
    }
    private String name;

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
        return "fu{name = " + name + "}";
    }
}








class zi extends fu{
    @Override
    public void show() {
        System.out.println("子类的show方法");
    }
}