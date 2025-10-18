package 集合练习题;

import java.util.ArrayList;

public class 添加自定义类型 {
    public static void main(String[] args) {
        //定义一个集合 添加学生对象 且遍历
        //学生属性为姓名和年纪
        //创建集合
        ArrayList<gf> list = new ArrayList<>();
        //创建学生对象,
        gf baby=new gf("小冯",19);
        gf sweetBaby=new gf("小妮",3);
        gf favouriteBaby=new gf("小妞",19);
        //添加元素
      list.add(baby);
      list.add(sweetBaby);
      list.add(favouriteBaby);
        //遍历集合
        for (int i = 0; i < list.size(); i++) {
            //i是索引
            //list.get(ii)才是元素(学生对象)
            gf x = list.get(i);
            System.out.println(x.getName()+","+x.getAge());
        }
    }
}
