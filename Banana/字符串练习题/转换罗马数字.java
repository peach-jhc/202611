package 字符串练习题;

import java.util.Scanner;
import java.util.StringJoiner;

public class 转换罗马数字 {
    public static void main(String[] args) {
        //录入一个字符串,要求长度小于9 只能是数字
        //将内容转化成罗马数字
        //罗马数字没0 如果包含0 可以变成""
        Scanner sc = new Scanner(System.in);
        String str;
        while (true) {
            System.out.println("录入一个数字");
            str = sc.nextLine();
            boolean flag=checkstr(str);
            if(flag){break;}else{
                System.out.println("您录入的字符串不符合要求,请重新输入");
                continue;
            }
        }
        StringJoiner sj = new StringJoiner(" , ","[","]");
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);//这里得到的不是数字哟 是字符1 2 3 4 5 6 7 8 9
            int number=c-48;//利用ASCll表让字符变数字
           // System.out.println(c);//这里得到的是数字哟 是数字1 2 3 4 5 6 7 8 9
            String s=changeLm(number);
          //  System.out.print(s);
           sj.add(s);
        }
        System.out.println(sj);
    }
    //我要写一个方法检查我录入的字符串是不是只是数字且小于九位的 返回boolean类型值
    public static boolean checkstr(String str){
        if(str.length()>9){return false;}//检查长度是否小于9
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);//0~9
            if(c<'0'||c>'9'){return false;}}
            return true;//这个要卸载循环外面 理解
        }
     //我要写个查表法让数字和数据产生关系
    public static  String changeLm(int number){
        //定义一个数组,让数字和罗马数字数组的索引产生关系
        String[]arr={"","I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        return arr[number];
    }
    }

