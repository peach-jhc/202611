package 接口.案例题;

public class BasketballStudent extends Student {
    @Override
    public void study() {
        System.out.println(getName()+"蓝球学员学习打蓝球");
    }

    public BasketballStudent() {
    }

    public BasketballStudent(String name, int age) {
        super(name, age);
    }
}
