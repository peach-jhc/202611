package 正则表达式;

public class 知识点4 {
    public static void main(String[] args) {
        //预定义字符(只匹配一个字符)
        /*  . 匹配任意字符
            \d表示一个数字==[0-9]
            \D非数字==[^0-9]
            \s一个空白字符 [\t\n\\x0B\f\r]
            \S非空白字符==[^\s]
            \w 单词字符==[a-zA-Z_0-9]
            \W非单词字符==[^w]
                */

        //. 匹配任意字符
        System.out.println("日".matches(".."));//false 一个.只对应一个字符
        System.out.println("日".matches("."));//true
        System.out.println("日你".matches(".."));//true
        System.out.println(".........");
         // \\d表示一个数字==[0-9]
         //简单记 在Java里 \\表示\ \表示转义
        System.out.println("99".matches("\\d"));//false 不匹配
        System.out.println("999".matches("\\d\\d\\d"));//true 匹配且满足
        System.out.println(".........");
        // \\w只能是以为单词字符==[a-zA-Z_0-9]
        System.out.println("jh".matches("\\w"));//false 不匹配
        System.out.println("j".matches("\\w\\w"));//false 不匹配
        System.out.println("JHC".matches("\\w\\w\\w"));//true匹配且满足
        System.out.println("你".matches("\\w"));//false 匹配不满足
        System.out.println(".........");
        //\\W 非单词字符==[^\\w]
        System.out.println("你".matches("\\W"));//true 匹配且满足
        System.out.println("以上都只能校验单个的字符");





    }
}
