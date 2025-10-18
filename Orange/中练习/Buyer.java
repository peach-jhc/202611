package 中练习;

public class Buyer extends AdminStaff {
    public Buyer() {
    }

    public Buyer(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    @Override
    public void work() {
        super.work();
        System.out.println("(采购!)");
    }
}
