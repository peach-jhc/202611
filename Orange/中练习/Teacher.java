package 中练习;

import 小练习.Employee;

public class Teacher extends Employee {
    public Teacher() {
    }

    public Teacher(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    public void teach(){

        System.out.println("教研部");
    }

    @Override
    public void work() {
        super.work();
    }
}
