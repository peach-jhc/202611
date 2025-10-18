package 包装类;

public class 知识点1 {
    public static void main(String[] args) {
        //包装类:基本数据类型对应的引用数据类型
        //用一个对象吧基本数据类型包装

        //除了int的包装类是ingeger char是Character
        //其他都是首字母大写

        //1.利用构造方法获取Integer对象(了解就行 JDK5以前)
        //Integer i1=new Integer(1);
        //2.用静态方法获取Integer对象(了解就行 JDK5以前)
        //Integer i = Integer.valueOf(1);

        //面试：两种方式创建的对象new出来的地址值都不一样
        //静态方法创建的.valueof的-128~127是Java在数组里面创建好的对象
        //所以-128~127的对象的地址值是一样的 其他用静态方法创建的值地址值不一样
        //Java设计好数组 为了节约内存


    }
}
