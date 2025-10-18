package 字符串练习题;

import java.sql.SQLOutput;
import java.util.Scanner;

public class 金额转换 {
    public static void main(String[] args) {
        //1.键盘录入一个数字金额 且做有效的判断
        Scanner sc = new Scanner(System.in);
        int money ;
        while (true) {
            System.out.println("请录入一个金额");
             money = sc.nextInt();
            if (money >= 0&&money <= 9999999) {break;
            }else{
                System.out.println("金额无效");
            }
        }
        System.out.println("我录入的金额是"+money);
        //2.数字变成大写 用查表法
        //得到money里的每一位数字
        String moneyStr = "";//表示钱的大写啊
        while(true){
            //从右往左获取
            int ge=money%10;
            String s=getCapitalNumber(ge);
            //把转换后的大写凭借在moneyStr
            moneyStr=getCapitalNumber(ge)+moneyStr;;
            money=money/10;
           //如果每位都获取了,那么money记录的就是0 就要结束循环了
            if(money==0){break;}
        }
        System.out.println(moneyStr);
        //3.在前加0 补到7位
        int count=7-moneyStr.length();
        for (int i = 0; i < count; i++) {
            moneyStr="零"+moneyStr;
        }
        System.out.println(moneyStr);
        //4.插入单位
        //定义一个数组表示单位
        String[]arr={"佰","拾","萬","仟","佰","拾","元"};
        //           玖  玖  玖   玖    玖  玖   玖
        //遍历moneyStr 然后把arr的单位插入进去
        String result="";
        for (int i = 0; i < moneyStr.length(); i++) {
            char c =moneyStr.charAt(i);
            //把大写的数字和单位拼接在result中
            result=result+c+arr[i];
        }
        System.out.println("你输入的金额大写为"+":"+result);

    }
    //我需要定义一个方法查表法用来把数字变成大写的
    //我需要一个数字
    //结果值需要返回
    public static String getCapitalNumber(int number) {
        //定义数组 让数字和大写的中文产生关联
        String []arr={"零","壹","貳","肆","叄","伍","陸","柒","捌","玖"};
        //返回结果
        return arr[number];
    }
}
