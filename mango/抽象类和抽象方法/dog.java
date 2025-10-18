package 抽象类和抽象方法;

public class dog extends Animal
{
    public dog() {
    }

    public dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("狗在吃屎");
    }
}
