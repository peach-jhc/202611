import java.sql.SQLOutput;

public class 封装 {
    //封装:告诉我如何正确设计对象的属性和方法
    //对象代表啥子,就要封装对应的数据 提供数据对应的行为
    //人画圆 人关门


    //封装的好处:自己会设计对象
    //公司把所有可能面向的对象都写了  意思就是你只需要调用
    //比如字符串
    public static void main(String[] args) {
        String s="65sad1651dsa6c1as";
        int length=s.length();//长度
        System.out.println(length);


        String ss=s.toUpperCase();//转大写
        System.out.println(ss);



    }


}
