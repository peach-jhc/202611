package 测试题;

import java.util.Scanner;

public class 测试题会员打折 {
    public static void main(String[] args) {
        //总价1000 会员1级9折扣 2-8 3-7 其他数字默认非会员不打折

        //分析1.键盘录入
        //用ifelseelse判断会员等级决定打几折
        int price=1000;
        Scanner sc = new Scanner(System.in);
        System.out.println( "请您告诉我您会员等级,我为您查询");
        int n = sc.nextInt();
        if (n==1) {
            System.out.println("尊贵的一级会员为您打九折打折后请支付"+price*0.9+"刀");
        }else if (n==2) {
            System.out.println("尊贵的二级会员为您打八折打折后请支付"+price*0.8+"刀");
        }else if(n==3) {
            System.out.println("尊贵的三级会员为您打七折打折后请支付"+price*0.7+"刀");
        }else {
            System.out.println("不好意思,您不是会员 不打折的 请支付"+price+"刀");
        }
    }
}
