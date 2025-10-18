package 工具类;

import java.util.ArrayList;

public class TestStudent {
    public static void main(String[] args) {
        //创建集合存储学生啊
        ArrayList<Student> list = new ArrayList<Student>();
        //创建三个学生
        Student s1 = new Student("吉",19,"男");
        Student s2 = new Student("航",20,"男");
        Student s3 = new Student("程",21,"男");
        //添加在集合里面
        list.add(s1);
        list.add(s2);
        list.add(s3);
        //调用刚写的工具方法 计算最大年纪
        int maxAgeStudent = StudentUtil.getMaxAgeStudent(list);
        System.out.println(maxAgeStudent);
    }
}
