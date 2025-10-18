package 测试题;

public class 测试题人肉计算器 {
    public static void main(String[] args) {
        //需求:定义一个方法,求长方体的周长,将结果在方法中执行打印
        //目标:根据不同需求,选择定义无参方法还是带参方法
        method(12.5,88.888);


    }
    public static void method(double number1, double number2) {
        double result = 2*(number1 + number2);

        System.out.println(result);
    }

}
