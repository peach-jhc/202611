package static关键字学习;

import 学生信息练习题.Student;

public class StudentTest {
    public static void main(String[] args) {
      Student类 s1=new Student类();
      s1.setName("吉航程");
      s1.setAge(18);
      s1.setGrade(100);
      Student类.setTeachName("MAX");


      System.out.println(s1.toString());

        Student类 s2=new Student类();
        s2.setName("黄航程");
        s2.setAge(19);
        s2.setGrade(150);

        System.out.println(s2.toString());

    }
}
