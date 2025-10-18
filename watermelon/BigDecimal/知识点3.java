package BigDecimal;

import java.math.BigDecimal;

public class 知识点3 {
    public static void main(String[] args) {
        //BigDecimal底层存储方式

        //BigDecimal a=new BigDecimal("0.226");
        //它是便利这个字符串 把每个元素的ASKll表的序号存在一个一维数组
        //[48,46,50,50,54]对应0 . 2 2 6
        //如果有负号 那么-(askll49)也占有一个

        BigDecimal a=BigDecimal.valueOf(0.226);
        BigDecimal b=BigDecimal.valueOf(123.226);
        BigDecimal c=BigDecimal.valueOf(-1.5);
        BigDecimal d=new BigDecimal("0.226");
        //总结
        //BigDecimal就是解决比较大的小数和很大的小数运算精确度失真
        //如果较大用字符串方式获取对象
        //如果不是很大用静态方法获取对象
        //常见操作:+-*/ 只是/的时候可以设置舍入模式 这个要去看API


    }
}
