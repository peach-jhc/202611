package 接口.案例题;

public class PingPongCoach extends teacher implements SpeachEnglish{
    @Override
    public void teach() {
        System.out.println(getName()+"乒乓球教练教打乒乓球");
    }

    public PingPongCoach() {
    }

    public PingPongCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void speak() {
        System.out.println(getName()+"乒乓球教练学习英文");
    }
}
