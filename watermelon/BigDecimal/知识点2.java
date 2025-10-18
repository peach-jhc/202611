package BigDecimal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class 知识点2 {
    public static void main(String[] args) {
        //add+
        //stubract-
        //multiply*
        //divide/
        //除法方法重写 public BigDecimal divide(BigDecimal val,精确几位,舍入模式);

        //加法
        BigDecimal a=new BigDecimal("0.1");
        BigDecimal b=new BigDecimal("0.01");
        System.out.println(a.add(b));//0.11

        //减法
        System.out.println(a.subtract(b));//0.09
        //乘法
        System.out.println(a.multiply(b));//0.001
        //除法
        System.out.println(a.divide(b));//10 结果可以是小数 但是无限小数就报错哦 就要用除法的重写
        //除法方法的重写
       BigDecimal c=BigDecimal.valueOf(10.0);
       BigDecimal d=BigDecimal.valueOf(3.0);
        System.out.println(c.divide(d, 2, RoundingMode.HALF_UP));
        //舍入方式
        //up:
        //down:
        //ceilng
        //floor:
        //half_up:四舍五入 ,,其他的要用的去API里面找就行了 有解释
        //half_down:
    }
}
