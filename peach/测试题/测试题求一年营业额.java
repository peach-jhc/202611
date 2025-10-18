package 测试题;

public class 测试题求一年营业额 {
    public static void main(String[] args) {
        //目标:掌握带返回值的方法的定义和调用格式
        //直接调用
        getSum(30,50,80);

        //赋值调用
        int sum=getSum(30,50,80);
        System.out.println(sum);

        //输出调用
        System.out.println(getSum(30,50,80));

        //求全年的营业额
        //第一个季度
        int sum2=getSum(30,50,80);
        //第二个季度
        int sum3=getSum(50,90,110);
        //第三个季度
        int sum4=getSum(110,180,190);
        //第四个季度
        int sum6=getSum(200,210,220);
        //求全年
        int sum5=sum2+sum3+sum4+sum6;
        System.out.println(sum5);

    }
    public static int getSum(int a, int b,int c) {
        int result = a+b+c;
        return result;//放回给方法的调用处
    }
    //什么时候要用到有返回值的方法?
    //在调用处根据方法结果,去编写另一段代码

    /*有返回值方法的定义
    public  static 返回值类型 方法名(参数){
        方法体;
        return;
    }*/


    //有返回值方法的调用格式
    //直接 赋值(最常见) 输出


    //有返回值方法的参数的运行过程

}
