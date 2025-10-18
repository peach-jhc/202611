public class 跳转控制的语句 {

    public static void main(String[] args) {
        //跳转控制语句:在循环的过程中,跳转到其他语句上执行//

        //案例:小老虎吃五个包子 第三个有虫子不吃了

        for(int i=1;i<=5;i++){
            if(i==3){continue;}//跳过第三个包子 结束本次循环 继续下次循环
            System.out.println("小老虎在吃第"+i+"个包子");
        }
        //小老虎吃包子 有五个包子 吃了三个就饱了就不吃了
        for(int i=1;i<=5;i++){
            System.out.println("小老虎在吃第"+i+"个包子");
            if(i==3){break;}//break结束整个循环 直接跳出循环外

        }

    }
}
