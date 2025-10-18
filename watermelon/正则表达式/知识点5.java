package 正则表达式;

public class 知识点5 {
    public static void main(String[] args) {

        //X? X,一次或0次
        //X* X,0次或多次
        //X+ X,一次或者多次
        //X{n} X,正好n次
        //X{n,} X,至少n次
        //X{n,m} X,至少n但是不操过m次


        //必须是数组 字母 下划线 至少6位
        System.out.println("1314_520".matches("\\w{6,}"));//true  X{n,} X,至少n次
        System.out.println("52000".matches("\\w{6,}"));//false 小于6次
        System.out.println("..........");
        //必须是数字和字符 必须是4位
        System.out.println("9999".matches("[a-zA-Z0-9]{4}"));//true
        System.out.println("999_".matches("[a-zA-Z0-9]{4}"));//匹配不满足
        System.out.println("999_".matches("[a-zA-Z_0-9]{4}"));//true
        System.out.println("999_".matches("[\\w&&[^_]]{4}"));//false
        //JavaJDK17API里面也有 需要用你就去找
    }
}
