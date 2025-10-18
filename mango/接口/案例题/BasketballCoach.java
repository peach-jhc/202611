package 接口.案例题;

public class BasketballCoach extends teacher{
    @Override
    public void teach() {
        System.out.println(getName()+"蓝球教练教打蓝球");
    }

    public BasketballCoach() {
    }

    public BasketballCoach(String name, int age) {
        super(name, age);
    }
}
