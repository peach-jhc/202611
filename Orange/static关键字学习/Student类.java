package static关键字学习;

public class Student类 {
    private String name;
    private int age;
    private int grade;
    public static String TeachName;
    //属于类 随着类加载
    //可以用对象调用 建议用类调用
    //共享

    public Student类() {
    }

    public Student类(String name, int age, int grade, String TeachName) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.TeachName = TeachName;
    }

    /**
     * 获取
     * @return TeachName
     */
    public static String getTeachName() {
        return TeachName;
    }

    /**
     * 设置
     * @param TeachName
     */
    public static void setTeachName(String TeachName) {
        Student类.TeachName = TeachName;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * 获取
     * @return grade
     */
    public int getGrade() {
        return grade;
    }

    /**
     * 设置
     * @param grade
     */
    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String toString() {
        return "Student类{name = " + name + ", age = " + age + ", grade = " + grade + ", TeachName = " + TeachName + "}";
    }
    public void show(){
        System.out.println( name+age+grade+TeachName);
    }
}
