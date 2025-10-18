package 接口.接口多学三招.第三招;

public interface InterA {
    //print1和print2都是默认方法
    public default void print1() {
        System.out.println("print1方法开始执行了");
       print3();
    }
    public default void print2() {
        System.out.println("print2方法开始执行了");
        print3();
    }
    //普通的私有方法,给默认方法服务的
    private  void print3() {
        System.out.println("记录程序在运行的细节,这里有100行代码");
    }
    // print4这是静态的方法
    public static void print4() {
        System.out.println("prin4方法开始执行了");
        print5();
}
    //静态的的私有方法,给静态方法服务的
    private  static void print5() {
        System.out.println("记录程序在运行的细节,这里有100行代码");
    }

}
