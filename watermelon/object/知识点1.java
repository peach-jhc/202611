package object;

public class 知识点1 {
    public static void main(String[] args) {
        //object是Java的顶级父类,所有的类都直接或者间接继承Object类
        //Object只有空参构造
        //public String toString() 返回对象的字符串形式
        //public boolean equals(object obj) 比较两个对象是否相等
        //protected object clone(int a) 对象克隆

        System.out.println(new Object().toString());//java.lang.Object@4eec7777
        //打印的是地址值
        //system是类名
        //out是静态变量
        //system.out获取打印对象
        //println表示要打印的内容
        //核心逻辑:当我们打印一个对象的时候,底层要调用toString方法,把对象变成字符串
        //然后再打印在控制台上,打印完毕换成处理

        //默认情况Object类中的toString方法返回的是地址值
        //所以,打印一个对象就是地址值

        //如果我不想看见地址值我想看见对象内部的属性值怎么办?
        //处理方案:重写父类的Object类中的toString方法
        student stu=new student("张三",23);
        System.out.println(stu.toString());// 这就打印的是对象内部的属性值
        //结论:如果打印一个对象 想要看见属性值 重写toString方法就可以了 就是那个小插件



    }
}
