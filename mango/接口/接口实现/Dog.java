package 接口.接口实现;

public class Dog extends Animal  implements Swim{
    @Override
    public void eat() {
        System.out.println("狗在吃屎");
    }

    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void swim() {
        System.out.println("狗在狗刨式");
    }
}
