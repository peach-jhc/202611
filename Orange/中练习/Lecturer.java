package 中练习;

public class Lecturer extends Teacher{
    public Lecturer() {
    }

    public Lecturer(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    @Override
    public void work() {
        super.work();
        System.out.println("(授课)");

    }
}
