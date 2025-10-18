package object;

public class 知识点3 {
    public static void main(String[] args) throws CloneNotSupportedException {
        //protected object clone(int a) 对象克隆
        //可以把A对象的属性值完全拷贝给B对象,也叫对象拷贝和对象复制
     student s1=new student("吉航程",23);
        student clone = (student) s1.clone();
        System.out.println(s1.toString());
        System.out.println(clone.toString());
        //细节
        //方法在底层会帮我们创建一个对象,且把原对象中的数据拷贝过去
        //书写细节:类中重写object中clone方法 2.让Javabean类实现Cloneable接口
        //3.创建对象且调用clone方法

        //扩展
        //浅克隆:基本数据类型copy就行 引用数据类型传递一样的地址值 但是一个变都要变
        //因为他们指向的地址值都一样

        //深拷贝:基本数据类型一样  引用数据类型它会重新创建一个新的地址值 然后它会把原地址的数据拷贝在新地址
        //然后把这个新的地址值给引用数据类型(我说的够清楚了吧 现在理解到了) 这种不影响互相
        //字符串复用:字符串数据类型也是把串池的地址值给拷贝到新数组
        //object的clone是浅克隆
        s1.setName("黄航程");
        System.out.println(s1.toString());
        System.out.println(clone.toString());
        //深克隆自己去写嘿烦 就是一段程序 或者第三方工具(别人的代码)
    }
}
