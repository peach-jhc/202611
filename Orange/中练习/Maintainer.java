package 中练习;

public class Maintainer extends AdminStaff {
    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public Maintainer() {
    }

    public Maintainer(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    @Override
    public void work() {
        super.work();
        System.out.println("(维护)");
    }
}
