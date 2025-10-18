package 综合练习题;

public class Test {
    public static void main(String[] args) {
       Dog dog = new Dog(2,"黑色");//创建狗对象
        Cat cat=new Cat(1,"白色");//创建猫对象
        Person JHC=new Person("吉航程",23);//创建人对象

        JHC.KeepPet(dog,"粑粑");
        JHC.KeepPet(cat,"小鱼干");

    }
}
