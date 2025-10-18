package 静态变量;

public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student("吉航程",23,"男");
        Student s2=new Student("冯国梅",22,"女");
        s1.study();s1.show();
        s2.study();s2.show();

    }
}
