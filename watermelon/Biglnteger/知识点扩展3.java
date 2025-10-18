package Biglnteger;

import java.math.BigInteger;

public class 知识点扩展3 {
    public static void main(String[] args) {
        //对计算机来没说有数据类型概念的 任何东西都是01010001000000000.........
        //数据类型是编程语言自己规定的

        //断点调试:debug模式运行代码
        BigInteger bd   = new BigInteger("27670116110564327424");
        System.out.println(bd);
        //数组最多能存储21亿的元素
        //每一位元素能表示42亿
        //所以BigInteger能表示的最大的数字是42亿的21亿次方(电脑扛不住)

        //总结:biginteger就是表示一个大整数
        //创建方式:1.new创建一个对象 2.用静态方法biginteger.valueof();
        //常见操作:+-*/ 商和余 max/min pow equals 转换类型
        }
}
