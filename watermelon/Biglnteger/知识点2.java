package Biglnteger;

import java.math.BigInteger;

public class 知识点2 {
    public static void main(String[] args) {
        //biginteger常见方法
        //add(+)
        //subtract(-)
        //multiply(*)
        //divide(/)
        //divideAndRemainder(获取商&余):返回数组 index0是商 index1是余
        //equals(比较是否相同的)
        //pow(次幂)
        //max/min(返回最大||最小值)
        //intValue(转为int类型整数,超出范围数据有误) double long同理
        BigInteger a = BigInteger.valueOf(1000);
        BigInteger b = BigInteger.valueOf(100);
        //+
        BigInteger add = a.add(b);
        System.out.println(add);//1100
        //-
        BigInteger subtract = a.subtract(b);
        System.out.println(subtract);//900
        //*
        BigInteger multiply = a.multiply(b);
        System.out.println(multiply);//10000
        ///
        BigInteger divide = a.divide(b);
        System.out.println(divide);//10
        //商和余
        BigInteger[] bigIntegers = a.divideAndRemainder(b);
        for (int i = 0; i < bigIntegers.length; i++) {
            System.out.println(bigIntegers[i]);
            //10和0
        }
        //比较是否相同的
        boolean equals = a.equals(b);
        System.out.println(equals);//false
        //次幂
        BigInteger pow = a.pow(3);//这里参数写int型的数字 不能写变量
        System.out.println(pow);//1000000000
        //max返回最大值(只是比较 不会创建新的max值 谁大返回谁的地址值)
        BigInteger max = a.max(b);
        System.out.println(max);//1000
        //min返回最小值(只是比较 不会创建新的min值 谁小返回谁的地址值)
        BigInteger min = a.min(b);
        System.out.println(min);//100
        //转化为int型
        int i = a.intValue();
        System.out.println(i);//1000
        BigInteger sum = BigInteger.valueOf(2147483666L);
        int i1 = sum.intValue();
        System.out.println(i1);//为什么是-2147483630?因为这个数超出了int 是LONG型
        long l = sum.longValue();
        System.out.println(l);//2147483666 这个对的 因为它在LONG的范围呢
        BigInteger sum2 = BigInteger.valueOf(4000000);
        double v = sum2.doubleValue();
        System.out.println(v);//4000000.0

    }
}
