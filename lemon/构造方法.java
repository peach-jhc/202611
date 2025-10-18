public class 构造方法 {
    /*格式:public class student{
      修饰符 类名(参数){方法体}
                             }*/
    //特点:方法名和类名一样 大小写也一样
    //没返回值类型的 void都没
    //return也不能写


    //创建对象由虚拟机调用 手动不可以
    //创建一次 它调用一次
    public static void main(String[] args) {
        //创建对象
        GirlFriend grone = new GirlFriend();//小括号不写就是调用空参数构造
        //为什么没报错? 因为我没写构造方法,虚拟机自己帮我加了一个构造方法
        //空参构造⬆️

        GirlFriend grtow = new GirlFriend("小冯",18,"御姐");
        //带参构造⬆️
        System.out.println(grtow.getGender());
        System.out.println(grtow.getAge());
        System.out.println(grtow.getName());
        //总结:
        //构造方法有两种 带参和无参
        //如果没定义构造方法,系统将给出一个默认的无参数构造方法
        //如果你定义了构造方法,它就不给了

        //可以重载构造方法,可以写很多个
        //建议:无论是否使用,都要把无参数构造和带全参数的构造写起


    }
}
