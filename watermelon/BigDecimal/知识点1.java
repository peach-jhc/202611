package BigDecimal;

import java.math.BigDecimal;

public class 知识点1 {
    public static void main(String[] args) {
        //计算机中的小数:有时候存储不精确
        //原因:十进制转成二进制的时候 有些小数比如0.9 转换二进制55位
        //原因"如下
        //float 4B 32bit 存储小数部分23bit其他舍去
        //double8B 64bit 存储小数部分52bit其他舍去

        //BigDecima就是用来小数精确运算的
        //用来表示很大的小数(占的bit位)
        //也是内部值不能被更改
        //也有一个BigDecimal.valueOf

        BigDecimal a = new BigDecimal(0.01); //运行结果乱七八糟 这种方式有可能不精确 不建议使用
        System.out.println(a);
        BigDecimal b = new BigDecimal(0.9);//运行结果乱七八糟 这种方式有可能不精确 不建议使用
        System.out.println(b);

        BigDecimal c = new BigDecimal("0.01");//0.01 用字符串的方式精确
        System.out.println(c);
        BigDecimal d = new BigDecimal("0.09");//0.09 用字符串的方式精确
        System.out.println(d);

        BigDecimal add = c.add(d);
        System.out.println(add);//准确的结果0.10

        //通过静态方法获取对象
        BigDecimal bigDecimal = BigDecimal.valueOf(10);//10.0的方式参与计算
        System.out.println(bigDecimal);//10

        //两种方式的区别
        //如果表示的数字不大,没有超出double的范围,建议使用value of方法创建
        //如果表示的数字很大 超出了double的范围 建议使用构造方法(传字符串的那个)
        //3.如果传递的是[0,10]之间的整数 那么方法也创建好了对象 不会new(和Biginter那个-16~16差不多) 为了节约内存

        //验证3.0
        BigDecimal bigDecimal2 = BigDecimal.valueOf(10);
        BigDecimal bigDecimal3 = BigDecimal.valueOf(10);
        System.out.println(bigDecimal2.equals(bigDecimal3));//true数据值
        System.out.println(bigDecimal2==bigDecimal3);//true比较的地址值 所以是同一个对象
        //只有整数才行 如果是double类型的小数 比如10.0和10比较就是false
        //因为小数都是new出来的



    }
}
