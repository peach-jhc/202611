package 测试题;

public class 测试题求和 {
    public static void main(String[] args) {
        //求1-10之间的和
        //分析:先得到1--5
        //再用累加去运算
        int sum = 0;
        //1.求和的变量不能定义在循环里面,因为变量只在所属的大括号有效
        //2.如果把变量定义在循环里面,只在当前循环有效
        //本次循环之后 就在内存中消失了 第二次重新定义一个新的变量sum
        for (int x = 1; x <= 100000; x++) {
            //System.out.println(sum);
            sum=sum+x;
        }
        System.out.println(sum);



    }
}
