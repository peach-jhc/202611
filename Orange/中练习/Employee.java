package 中练习;

public class Employee {
    private String Id;
    private String Name;
    private int Salary;

    public Employee() {
    }

    public Employee(String Id, String Name, int Salary) {
        this.Id = Id;
        this.Name = Name;
        this.Salary = Salary;
    }

    /**
     * 获取
     * @return Id
     */
    public String getId() {
        return Id;
    }

    /**
     * 设置
     * @param Id
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * 获取
     * @return Name
     */
    public String getName() {
        return Name;
    }

    /**
     * 设置
     * @param Name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * 获取
     * @return Salary
     */
    public int getSalary() {
        return Salary;
    }

    /**
     * 设置
     * @param Salary
     */
    public void setSalary(int Salary) {
        this.Salary = Salary;
    }

    public String toString() {
        return "Employee{Id = " + Id + ", Name = " + Name + ", Salary = " + Salary + "}";
    }
    public void word(){
        System.out.println(getName()+"员工在工作");
    }
}
