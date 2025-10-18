package 字符串练习题;

public class 字符串反转 {
    public static void main(String[] args) {
        //定义一个方法 实现字符反转
        //键盘录入一个字符串 调用方法后输入打印在控制台使他反转
        String s=reverser("我操你妈");
        System.out.println(s);
    }
        //我需要定义一个方法使字符串反转
        //我需要一个字符串
        //结果需要返回一个反转了的字符串

    public static String reverser(String s) {
        String result="";
        for (int i = s.length()-1; i >= 0; i--) {
            //依次表示字符串的每个索引 倒着的
            char c = s.charAt(i);
           result=result+c;
        }return result;
    }
}
