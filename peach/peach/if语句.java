import java.util.Scanner;

public class if语句 {
    public static void main(String[] args) {
        //顺序结构 默认的 顺序从上往下

        //分支结构 格式1:if(){ (关系表达式)}//
        //true执行 false不执行 跳过直接执行其他语句3
        //可以不执行
        //案例:老丈人请喝酒
        //键盘录入女婿酒量 如果大于2 老丈人说 "小伙子不错的哟"
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入酒量");
        int a = sc.nextInt();
        if (a > 2) {
            System.out.println("小伙子不错的哟");
            //如果是boolean类型 小括号直接写变量就行 省略==

        }

    }
}
