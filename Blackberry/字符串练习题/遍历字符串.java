package 字符串练习题;

import java.util.Scanner;

public class 遍历字符串 {
    public static void main(String[] args) {
        //public char charAt(int index):根据索引返回字符
        //peach
        //01234
        //public int length():返回字符串的长度

        //1.键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("写一个字符串儿");
        String s = sc.next();
        //遍历
        for (int i = 0; i < s.length(); i++) {
            //i表示字符串的每个索引
            char c = s.charAt(i);
            System.out.println(c);
        }

    }
}
