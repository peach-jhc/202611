package 字符串练习题;

import java.util.Scanner;
import java.util.StringJoiner;

public class 转换罗马数字自己写 {
    public static void main(String[] args) {
        //录入一个字符串,要求长度小于9 只能是数字
        //将内容转化成罗马数字
        //罗马数字没0 如果包含0 可以变成""
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            System.out.println("请输入");
             str = sc.nextLine();
            boolean flag =check(str);
            if (flag){break;}else{System.out.println( "你输入的数字不符合要求,请重试");
            }
        } StringJoiner sj = new StringJoiner(" . ","{","}");
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int number = c - '0';
            luoma(number);

            sj.add(luoma(number));
        }
        System.out.println(sj);



    }
    //我要写个方法用来验证它是否全是数字且在0~9之间的,返回值为boolean
    public static boolean check(String str) {
        if (str.length()>9){return false;}
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c < '0' ||c > '9') {return false;}
        }return true;
    }
    //我要写个查表法,让数字对应罗马数字
    public static String luoma(int number){
        String[]arr={"","I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        return arr[number];
    }
}
