package 小练习;

public class Cook extends Employee {
    public Cook() {
    }

    public Cook(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    @Override
    public void work() {
        super.work();
        System.out.println("==小明在炒菜");
    }
}
