package 集合练习题;

import java.util.ArrayList;

public class 添加用户对象判断是会否存在变形题 {
    public static void main(String[] args) {
        //返回的不是false和true 是存在返回对应的索引 不存在返回-1
        ArrayList<user> list = new ArrayList<>();
        user u11=new user("123","123","123");
        user u22=new user("1234","1234","1234");
        user u33=new user("1235","1235","1235");
        list.add(u11);
        list.add(u22);
        list.add(u33);
        int check = check(list, "1234");
        System.out.println(check);
    }
    public static  int check(ArrayList<user> list,String id) {
        for(int i=0;i<list.size();i++){
            if(list.get(i).getId().equals(id)){return i;}
        }return -1;
    }

}
