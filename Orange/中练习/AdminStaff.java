package 中练习;

import 小练习.Employee;

public class AdminStaff extends Employee {
    public AdminStaff() {
    }

    public AdminStaff(String id, String name, double Salary) {
        super(id, name, Salary);
    }

    public void research  (){
        System.out.println("行政部");
    }

    @Override
    public void work() {
        super.work();
    }
}
