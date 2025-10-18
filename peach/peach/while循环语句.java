public class while循环语句 {
    public static void main(String[] args) {
        //while循环语句格式:初始化语句;while(条件判断语句){循环体语句;条件控制语句}
        //流程:先执行初始化,再判断如果为真(假结束),执行循环体和条件控制1234234234.........
        //案例:利用while循环打印1-100
        int a=1;
        while (a<=100){
            System.out.println(a);
            a++;
        }
        //for和while对比
        //区别:控制循环的变量for循环在里面 for循环结束不能再用这个变量
        //但是while在外面 while循环结束了还是可以用这个变量
        //相同点能用for一定可以用while改写 反之
        //for使用范围:知道次数或者范围
        //while使用范围:不知道次数和范围.只是知道循环的条件

        //案例:一张足够大的纸0.1mm,折叠好多次可以到达珠穆朗玛峰高度?
        //分析:只知道循环条件,不知道范围和次数 用while
        int b=0;
        double x=0.1;
        while(x<=8844430){b++;
            x=x*2;

        }
        System.out.println(b);

    }
}
