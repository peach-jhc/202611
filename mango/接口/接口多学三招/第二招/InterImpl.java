package 接口.接口多学三招.第二招;

public class InterImpl implements Inter{

    @Override
    public void method() {
        System.out.println("InterImpl重写的抽象方法");
    }
    //没@Override 不叫重写 只是在这个类定义了一个方法刚好也叫show
    public static void show() {
        System.out.println("InterImpl重写的抽象方法");
    }

}
