package AIP;

public class StringDemo2 {
    public static void main(String[] args) {
        //Java的比较方法
        // ==号比基本数据类型比的是数据值
        String s1="瑜伽";//串池
        String s2="瑜伽";//串池
        System.out.println(s1==s2);//true
        System.out.println("==================================================================================================");
        // ==号比引用数据类型比的是地址值
        String s3="瑜伽";//串池
        String s4=new String("瑜伽");//堆里的地址值
        System.out.println(s3==s4);//false
        System.out.println("==================================================================================================");







    }
}
