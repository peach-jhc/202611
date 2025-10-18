package 集合练习题;

import java.util.ArrayList;

public class 添加手机对象返回数据 {
    public static void main(String[] args) {
        //定义javabean类:phone
        //属性:品牌  价格
        // main方法中定义一个集合 存入三个手机对象
        //小米 1k 苹果8k 锤子2999 oppo 800
        //定义一个方法 将手机低于3k的手机信息返回

        ArrayList<phonee>list=new ArrayList<>();
        phonee iphone=new phonee("苹果",8000);
        phonee xiaomi=new phonee("小米",1000);
        phonee oppo=new phonee("oppe",800);
        phonee chuizi=new phonee("锤子",2999);
        list.add(iphone);
        list.add(xiaomi);
        list.add(oppo);
        list.add(chuizi);
        ArrayList<phonee> result = check(list);
        for (int i = 0; i < result.size(); i++) {
            System.out.println(result.get(i).getBrand()+result.get(i).getPrice());
        }

    }

    public static ArrayList<phonee> check(ArrayList<phonee>list){
       ArrayList<phonee>list1=new ArrayList<>();//返回多个的时候用一个容器存储
        for (int i = 0; i < list.size(); i++) {
        if (list.get(i).getPrice()<3000){
          list1.add(list.get(i));
        }
        }return list1;//返回这个容器就行了行
    }
}
