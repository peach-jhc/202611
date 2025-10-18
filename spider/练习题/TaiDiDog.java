package 练习题;

public class TaiDiDog extends Dog {
    @Override
    public void eat() {
        System.out.println("一直叫做"+getName()+"的"+getAge()+"岁的泰迪狗,在吃粑粑");
    }
}
