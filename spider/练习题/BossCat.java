package 练习题;

public class BossCat extends Cat {
    @Override
    public void eat() {
        System.out.println("一直叫做"+getName()+"的"+getAge()+"岁的波斯猫,在吃小饼干");
    }
}
