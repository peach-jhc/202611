package 接口.案例题;

public class PingPongStudent extends Student  implements SpeachEnglish{
    @Override
    public void study() {
        System.out.println(getName()+"乒乓球学员学习打乒乓球");
    }

    public PingPongStudent() {
    }

    public PingPongStudent(String name, int age) {
        super(name, age);
    }

    @Override
    public void speak() {
        System.out.println(getName()+"乒乓球学员学习英文");
    }
}
