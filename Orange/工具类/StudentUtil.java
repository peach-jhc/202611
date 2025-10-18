package 工具类;

import java.util.ArrayList;

public class StudentUtil {
    //先把他藏起来
    private StudentUtil() {};
    //写方法做事情
    public static int getMaxAgeStudent(ArrayList<Student> list){
        int maxAge = list.get(0).getAge();
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).getAge() > maxAge) {maxAge = list.get(i).getAge();}
        }return maxAge;
    }
}
