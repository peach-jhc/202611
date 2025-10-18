package AIP;

public class StringDemo3 {
    public static void main(String[] args) {
        //boolean equals(要比较的字符串)方法比较 要一模一样 大小写也要一样
        //boolean equalslgnoreCase(要比较的字符串) 忽略大小写

        //1.创建两个字符串对象
        String s1=new String("adc");
        String s2="Adc";
        //2.==号比较
        //基本数据类型,比数据值
        //引用数据类型比地址值
        System.out.println(s1==s2);
        //3.比较字符串里的内容是否相等 大小写也要一样
        boolean result=s1.equals(s2);
        System.out.println(result);
        //4.比较字符串的内容是否相等 可以忽略大小写的(只能是英文状态下Aa之类的)
        boolean result1=s1.equalsIgnoreCase(s2);
        System.out.println(result1);


    }
}
