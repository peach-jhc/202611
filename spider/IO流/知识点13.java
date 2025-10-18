package IO流;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class 知识点13 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        /*
        * String类中的方法:
        * */


        //1.编码
        String str="cao死你";
        byte[] bytes = str.getBytes();//默认UTF-8 一个英文1字节 一个中文3字节
        System.out.println(Arrays.toString(bytes));


        String str1="cao死你";
        byte[] bytes1 = str.getBytes("GBK");//指定GBK 英文1字节 中文2直接
        System.out.println(Arrays.toString(bytes1));

        //2.解码
        String str2=new String(bytes, "UTF-8");
        System.out.println(str2);
        String str3=new String(bytes1, "GBK");
        System.out.println(str3);
    }
}
