package math;

public class math知识点1 {
    public static void main(String[] args) {
        //math是一个帮助我们用语进行数学计算的工具类
        //static int int abs(int a) 返回某个值的绝对值
        /*static double ceil(double a) 向上取整 */
        /* static double flloor(double a) 向下取整*/
        /* static  int  round(float a)四舍五入*/
        /*static int max(int a,int b)获取两个int值中的较大值*/
        /*static double pow(double a,double b)返回a的b次幂*/
        /*public static double random()获的随机数 范围[0.0,1.0)*/
        /*
          Math.sqrt(4)) 开平方根
          Math.cbrt(27) 开立方跟
          */
        //方法都是静态的 只用用math类点调用方法
        //继承的object 而且是最终类 不允许被更改
        int abs = Math.abs(-88);
        System.out.println(abs);
        //Bug int取值范围:-2147483648到2147483647
        //如果没有正数和负数一一对应 ,那么传递负数的结果有误的
        System.out.println(Math.abs(-2147483648));//还是负数,因为没有相反数
        System.out.println(Math.abs(-2147483647));//正数
        //向上取整
        System.out.println(Math.ceil(12.8));//13.0
        System.out.println(Math.ceil(-12.8));//-12.0
        //向下取整
        System.out.println(Math.floor(101.1));//101
        System.out.println(Math.floor(-101.1));//-102
        //四舍五入
        System.out.println(Math.round(105.5));//106
        System.out.println(Math.round(-105.55));//-106
        System.out.println(Math.round(-105.4));//-105
        System.out.println(Math.round(105.3));//105
        //两个数较大值
        System.out.println(Math.max(100, 101.1));//101.1
        //两个数较小值
        System.out.println(Math.min(100, 101.1));//100
        //返回a的b次幂
        System.out.println(Math.pow(10, 9));//1.0e9
        //如果b是0-1之间 就是开根号
        System.out.println(Math.pow(4, 0.5));//2.0
        System.out.println(Math.pow(2,-2));//0.25
        //建议:一般b传递＞=1的数
        //有专门的开根号的方法 0.5 平方根
        System.out.println(Math.sqrt(4));//2
        //开立方
        System.out.println(Math.cbrt(27));//3
        //获取随机数[0-1) 不常用
        for (int i = 0; i < 100000; i++) {
            System.out.println(Math.floor(Math.random()*100+1));

        }
    }
}
