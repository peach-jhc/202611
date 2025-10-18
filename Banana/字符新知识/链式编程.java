package 字符新知识;

import java.util.Scanner;

public class 链式编程 {
    public static void main(String[] args) {
        //链式编程:当我们在调用一个方法的时候,不需要变量接受他的结果,可以继续调用其他方法
       int len= getString().substring(3).replace("5","6").length();
          System.out.println(len);
    }
    public static String getString(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请你输入一个字符串");
        String s = sc.nextLine();
        return s;
    }
}
