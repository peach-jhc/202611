package 测试题;

import java.util.Scanner;

public class 测试题相亲 {
    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        System.out.println("请输入我们自己的衣服时髦度");
        int myFashion=SC.nextInt();
        System.out.println("请输入约会对象自己的衣服时髦度");
        int herFashion=SC.nextInt();
      boolean result=(myFashion>herFashion);//用boolean变量定义他 结果
        System.out.println(result);
        System.out.println("....................................");

    }
}
