package 小练习;

public class Manager extends Employee{
    private double Bonus;
    //空参构造
    public Manager() {

    }
    //带全参构造 父类+子类
    public Manager(String id, String name, double Salary, double bonus) {
        super(id, name, Salary);
        Bonus = bonus;
    }

    public double getBonus() {
        return Bonus;
    }

    public void setBonus(double bonus) {
        Bonus = bonus;
    }

    @Override
    public void work() {
        super.work();
        System.out.println("==吉航程经理管理其他人");
    }
}
