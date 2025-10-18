public class 方法的重载 {
    //在同一个类中,定义了多个同名的方法,这些方法具有一样的功能
    //每个方法具有不同的参数类型活参数个数,这些同名的方法,就构成了重载关系了

    //简单记:同一个类中,方法名相同,参数类型不同,和返回值无关.
    //参数不同有:个数不同,类型不同,顺序不同
    public static void main(String[] args) {
        //调用
        byte m=10;
        byte n=10;
        compare(m,n);
    }
    //需求:使用方法重载思想,设计比较两个整数是否相同的方法
    //要求:要兼容全整数类型(byt long int short)

    //为什么功能一样的方法起名要一样?
    //1.可以不用记那么多单词
    //2.调用方法也不用麻烦
    public static void compare(short a1, short a2) {
        System.out.println("short");
        System.out.println("a1==a2");
    }
    public static void compare(int b1, int b2) {

        System.out.println("int");
        System.out.println("b1==b2");
    }
    public static void compare(long c1, long c2) {
        System.out.println("long");
        System.out.println("c1==c2");
    }
    public static void compare(byte d1, byte d2) {
        System.out.println("byte");
        System.out.println("d1==d2");
    }
}
