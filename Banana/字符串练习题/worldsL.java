package 字符串练习题;

import java.util.Scanner;

public class worldsL {
    public static void main(String[] args) {
        //键盘录入s,几个单词组成 单词之间用空格隔开
        //返回最后一个单词长度

        //倒着遍历
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个单词");
        String n = sc.nextLine();
        char[]arr=n.toCharArray();


        int end=arr.length-1;
        int start=end;
        for(;start>=0&&arr[start]!=' ';start--){}//这里应该写while比较好
        int len=end-start;
        System.out.println(len);




    }
}
