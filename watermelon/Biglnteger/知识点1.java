package Biglnteger;

import java.math.BigInteger;
import java.util.Random;

public class 知识点1 {
    public static void main(String[] args) {
        //int byte short long四种整数
        //1 2 4 8字节
        //Biginteger可以表示比long还长的整数
        //上限可以趋于无限

        //public Biginteger(int num,Random rnd) 获取随机大整数 范围[0~2的num-1次方]
        //public Biginteger(String val) 获取指定的大整数
        //public BigInteger(String val,int radix) 获取指定进制的大整数(这了解就行)
        //public static Biginteger valueOf(long val)静态方法获取Bigingeter的对象,内部有优化细节
        //对象一旦创建 内部记录的值不能改变 如果计算参数新的值 是它自动创建了一个新的biginteger对象
        //直接创建对象使用

        for (int i = 0; i < 100; i++) {
            System.out.println(new BigInteger(4, new Random()));
            //[0~2的四次-1]
        }

        System.out.println("00..00..00..00..00");
        System.out.println(new BigInteger("1000000000000000000000000000000000000000000"));
        //获得一个大整数 但是字符串只能输入整数 不能是其他的数据不然报错哦

        System.out.println(new BigInteger("100", 2));
        //前面是数字 后面是进制 打印台默认十进制转换显示 而且要和进制吻合

        System.out.println(BigInteger.valueOf(100));
        //细节:与第二种方法不同的是 valueOf取值很小 只能在long范围内 大于long要报错
        //2.优化了常用的数字  它提前创建了-16~16的对象 多次获取不得重新创建新的
        BigInteger bigInteger = BigInteger.valueOf(7);
        BigInteger bigInteger1 = BigInteger.valueOf(7);
        System.out.println(bigInteger==bigInteger1);//比的地址值 true
        //说明内存里只new了一个-16~16这33个数字才有这个优化

        //验证对象一旦创建 内部数据不发生改变
        //7+7
        BigInteger add = bigInteger.add(bigInteger1);
        System.out.println(add);//14 但是它没修改b和b1的值
        //而是产生了一个新的biginteger对象用来记录14





    }
}
