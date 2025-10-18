package 接口.接口多学三招.第一招;

public interface Inter {
    public abstract void print();
public default void show(){
    System.out.println("接口中的默认方法----show");
}
}

