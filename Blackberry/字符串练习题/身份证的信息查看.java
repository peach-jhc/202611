package 字符串练习题;

import java.sql.SQLOutput;

public class 身份证的信息查看 {
    public static void main(String[] args) {
        //1.定义一个字符串用来记录身份证号码
        String id="511681200107272814";
        //2.获取出生年月日 7--14
        String years=id.substring(6,10);
        System.out.println(years);
        String month=id.substring(10,12);
        System.out.println(month);
        String days=id.substring(12,14);
        System.out.println(days);
        //3.获取性别
        char gender= id.charAt(16);
        //要把'3'变成数字 用ascll表
        int x=gender-48;
        if(x%2==0){
            System.out.println("女孩子");
        }else{
            System.out.println("男孩子");
        }




    }
}
