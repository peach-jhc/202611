package 接口.接口实现;

public class Frog extends  Animal implements Swim{

    @Override
    public void eat() {
        System.out.println("青蛙在吃话梅核");
    }

    public Frog() {
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void swim() {
        System.out.println("..........");
    }
}
