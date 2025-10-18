package 集合练习题;

import java.util.ArrayList;

public class 添加用户对象判断是否存在 {
    public static void main(String[] args) {
        //main中定义一个集合,存入三个对象
        //用户属性为:id username password
        //要求:定义一个方法,根据id查找对应信息
        //如果存在返回ture 反之false
        System.out.println("===============");
        //1.创建集合
        ArrayList <user>list = new ArrayList();
        //2.创建三个用户对象
        user u1=new user("1329643709","迷人乏味","99jhcfgm");
        user u2=new user("18090277177","吉航程"," ");
        user u3=new user("13629090988","peach","12345xx54321");
        //3.把用户添加在集合里
        list.add(u1);
        list.add(u2);
        list.add(u3);
        //5.查看id是否存在
        boolean flag = check(list, "18090277177");
        System.out.println(flag);



    }
    //4.我要定义一个方法,根据id查询信息,我需要集合成员的id和集合.,结果值需要返回boolean类型
    public static boolean check( ArrayList <user>list,String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {return true;}
        }return false;
    }
}
