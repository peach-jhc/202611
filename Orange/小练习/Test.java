package 小练习;

public class Test {
    public static void main(String[] args) {
        Manager manager=new Manager("727","吉航程",19727.7,90000);

        System.out.println(manager.getId()+","+manager.getName()+","+manager.getSalary()+","+manager.getBonus());
        manager.work();
        manager.eat();

        System.out.println("==========================");

        Cook cook=new Cook();
        cook.setId("982");
        cook.setName("小明");
        cook.setSalary(2000);
        System.out.println(cook.getId()+","+cook.getName()+","+cook.getSalary());
        cook.work();
        cook.eat();
    }
}
