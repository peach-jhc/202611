package 中练习;

public class Tutor extends Teacher {
    public Tutor() {
    }

    public Tutor(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    @Override
    public void work() {
        super.work();
        System.out.println("(查阅作业)");
    }
}
