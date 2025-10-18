package 接口.接口实现;

public class Ribbit extends Animal {
    public Ribbit() {
    }

    public Ribbit(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("兔子吃小草");
    }
}
