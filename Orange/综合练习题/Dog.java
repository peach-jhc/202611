package 综合练习题;

public class Dog extends Animal{
    public Dog() {
    }

    public Dog(int age, String colour) {
        super(age, colour);
    }
    public void LookHome() {
        System.out.println(getClass().getName()+"在看家!!");
    }

    @Override
    public void eat(String soumething) {
        System.out.println("年纪为"+getAge()+"颜色为"+getColour()+"的狗在疯狂吃"+soumething);
    }
}
