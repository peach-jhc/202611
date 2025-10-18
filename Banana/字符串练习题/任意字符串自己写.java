package 字符串练习题;

import java.util.Random;
import java.util.Scanner;

public class 任意字符串自己写 {
    public static void main(String[] args) {
        //键盘录入字符串 打乱(修改字符串内容) sub和变成字符数组
        //从0索引开始和一个随机索引进行交换 tochar
        //把字符数组变成字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请录入一个字符串");
        String str = sc.nextLine();
        char[]arr=str.toCharArray();
        for (int i = 0; i < arr.length-1; i++) {
            Random r = new Random();
            int num = r.nextInt(arr.length);
            char x=arr[i];
            arr[i]=arr[num];
            arr[num]=x;
        }
        String result = new String(arr);
        System.out.println(result);
    }
}
