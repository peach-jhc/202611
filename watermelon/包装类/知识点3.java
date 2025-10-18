package 包装类;

import jdk.swing.interop.SwingInterOpUtils;

public class 知识点3 {
    public static void main(String[] args) {
        //Integer成员方法
        //Public static String toBinaryString()得到二进制
        //Public static String toOctalString()得到八进制
        //Public static String toHexString()得到十六进制
        //Public static int parselnt()将字符串类型的整数转换为Int型
        //类名点直接调用..

        //把整数转成二进制
        Integer i1=10;
        String binaryString = Integer.toBinaryString(i1);
        System.out.println(binaryString);
        //八进制
        System.out.println(Integer.toOctalString(100));
        //十六进制
        System.out.println(Integer.toHexString(123));

        //Java是强类型语言:每种数据在Java中都有各自的类型
        //计算的时候如果不是同一种类型,是无法计算的,要转成同一种类型
        int i=Integer.parseInt("2000");
        System.out.println(i);
        i=i+1;
        System.out.println(i);
        //细节:parseint()里面必须是数字 其他的报错不能其他
        //八种类型,除了Character都有parseXxx方法
        String str="true";
        Boolean.parseBoolean(str);
        System.out.println(str);

    }
}
