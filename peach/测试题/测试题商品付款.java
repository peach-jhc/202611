
import java.util.Scanner;

public class 测试题商品付款 {
    public static void main(String[] args) {
        /*拍卖商品600元起 键盘录入一个整数表示用户支付的钱 如果大于600
        那就支付成功 反之*/
        //分析:先键盘录入 再用ifelse表示两种不同的情况
        Scanner sc = new Scanner(System.in);
        System.out.println("您支付了好多钱?");
        int pay = sc.nextInt();
        if (pay >=600) {
            System.out.println("付款成功您购买了商品");}else {
            System.out.println("付款失败您未购买商品");}
    }
}
