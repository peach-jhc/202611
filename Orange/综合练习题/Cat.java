package 综合练习题;

public class Cat extends Animal {
    public void CatMouse(){
        System.out.println(getClass().getName()+"在抓老鼠");
    }

    @Override
    public void eat(String soumething) {
        System.out.println("年纪为"+getAge()+"颜色为"+getColour()+"的猫在疯狂吃"+soumething);
    }

    public Cat() {
    }

    public Cat(int age, String colour) {
        super(age, colour);
    }
}
