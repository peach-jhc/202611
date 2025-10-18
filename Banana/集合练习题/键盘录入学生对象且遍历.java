package 集合练习题;

import java.util.ArrayList;
import java.util.Scanner;

public class 键盘录入学生对象且遍历 {
    public static void main(String[] args) {
        //创建对象
        ArrayList<gf> list = new ArrayList<>();
        //键盘录入对象信息且添加在集合里
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            gf baby = new gf();
            System.out.println("请输入对象姓名");
            String name=sc.next();
            System.out.println("请输入对象年纪");
            int age=sc.nextInt();

            //把name和age 的值给 对象对象
            baby.setName(name);
            baby.setAge(age);
            //把对象添加在集合中
            list.add(baby);

        }
        System.out.println("你有"+list.size()+"个对象");//3
        for (int i = 0; i < list.size(); i++) {
            gf baby = list.get(i);
            System.out.println(baby.getName()+"," +baby.getAge());
        }

    }
}
