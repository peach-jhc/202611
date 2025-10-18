package 接口.接口多学三招.第一招;

public class InterImpl implements Inter {
    @Override
    public void show() {
        System.out.println("重写接口中的默认方法");
    }

    @Override
    public void print() {
        System.out.println("实现类重写的抽象方法");
    }
}
