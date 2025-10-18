import java.util.Scanner;
public class ifelse语句 {
    public static void main(String[] args) {
        //格式:if(){表达式1}else{表达式2}
        //先计算 如果为ture 执行1 如果为false执行2 再执行其他
        //必须执行一个
        //执行1了就不执行2
        System.out.println("..................................");
        //练习:如果身上的钱大于100吃牛排 不然吃臭豆腐
        //分析:先定义我身上的钱 再判断 再执行
        Scanner sc = new Scanner(System.in);
        System.out.println("你身上有好多钱?");
        int mymoney = sc.nextInt();
        if(mymoney>100){
            System.out.println("我今天吃牛排");
        }else{
            System.out.println("我今天吃臭豆腐");
        }

    }
}
