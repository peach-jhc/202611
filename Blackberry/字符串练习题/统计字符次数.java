package 字符串练习题;

import java.util.Scanner;

public class 统计字符次数 {
    public static void main(String[] args) {
        //键盘录入一个字符串,统计该字符串中大写 小写 数字字符出现次数

        //1.键盘录入字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("写一个字符串");
        String s = sc.nextLine();
        //2.统计---计数器思想
        //2.1定义三个计数器
        int bigcount=0;
        int middlecount=0;
        int smallcount=0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c>='a' && c<='z'){
                bigcount++;
                //char类型参与计算的时候要自动把类型提升为int,查询ascll表
            }else if(c>='A' && c<='Z'){
                middlecount++;
            }else if(c>='0' && c<='9'){
                smallcount++;
            }


        }
        System.out.println("您输入的字符串中大写字符有"+ middlecount+"个"+"小写字符有"+smallcount+"个"+"数字字符有"+bigcount+"个");

    }
}
