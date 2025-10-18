package 测试题;

public class 测试题回文数 {
    public static void main(String[] args) {
       /* //给一个整数x 是回文数打印true 反之false
        //分析1.键盘了录入一个数
        //2.把数字倒过来再与原数表示比较
        Scanner  scanner = new Scanner(System.in);
        System.out.println("请您要输入一个数字");
        int n = scanner.nextInt();
        int ge=n%10;
        int shi=n/10%10;
        int bai=n/100%10;
        int qian=n/1000%10;
        int wang=n/10000%10;
        if (ge==wang&&shi==qian){
            System.out.println(true);
        }else{
            System.out.println("false");
}*/
        //核心思路:把数字倒过来跟原来的数字进行比较
        //1.定义数字
        int x=12345;
        //定义一个临时变量用于记录x的值
        int temp=x;
        //记录倒过来之后的结果
        int num=0;
        //2.利用循环开始
        while(x!=0) {
            //从右往左获取数字的
            int ge=x%10;
            //修改一下记录x的值
            x=x/10;
            num+=ge;
        }
        //3.打印num
        System.out.println(num);
        //4.比较
        System.out.println("num==temp");




    }}
