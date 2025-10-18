public class switch的其他知识点 {
    public static void main(String[] args) {
        //default的位置和省略
        //位置:default不一定写在最后 可以在任意位置 但是建议写在最下面
        //省略:可以省略 语法没问题 但是不建议省略

        /*case穿透:break不省略就不跳出switch 只要遇到匹配的就一直
        执行匹配的语句和 ""匹配之后的语句""直到完毕或者遇到break或者遇到大括号为止*/
        //使用场景:如果多个case重复 就用case穿透去简化代码

        //switch新特性JDK12⬆️才有(就是简化了)
        /*int number = 1;
        switch (number) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");
                break;
            case 3:
                System.out.println("three");
                break;
            default:
                System.out.println("没有这种选项哦");
                break;
        }*/
        //简化之后
       /* int number=1;
        switch(number) {
            case 1->{System.out.println("one");}
            case 2->{System.out.println("two");}
            case 3->{System.out.println("three");}
            default -> {System.out.println("没有这种选项哦"); }
        }*/
        //用{}简化了break 运行的结果都一样
        //如果{}里只有一行代码那么可以省略括号 运行结果都一样
        int number=1;
        switch(number) {
            case 1->System.out.println("one");
            case 2->System.out.println("two");
            case 3->System.out.println("three");
            default -> System.out.println("没有这种选项哦");
        }
        /*if的第三种格式和switch的使用场景
        if的第三种格式一般用于范围判断
        switch一般用于把有限个数据一一列举让我们选择其一
         */
        //例如小明考试也可以用switch也能写 但是每个分数都要写一个
        //例如吃面条用if第三种格式也可以写 但是为了代码美观所以要用if


    }
}
