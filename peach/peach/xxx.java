public class xxx {
    public static void main(String[] args) {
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
            num=num*10+ge;
        }
        //3.打印num
        System.out.println(num);
        System.out.println(x);
        //4.比较
        System.out.println("num==temp");

    }
}
