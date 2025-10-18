package 正则表达式;

public class 知识点3 {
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
        //在Java中"\"表示转义字符 就是改变后面那个字符的原本含义
        //练习:以字符串的形式打印一个双引
        //System.out.println(""");
        //这样直接报错 因为在Java双引号有特殊含义 不是普通的字符
        // 第一个Java认为是字符串的开头 第二个要打印的它认为是字符串的结尾
        //第三个本来是结尾的 它确认为是开头  然后它找不到结尾后面内容以为全是需要打印的的 且报错
        System.out.println("\"");//这就对了 这里的\转义字符改变了后面"原本的含义 把他变成普通的字符而已
        System.out.println("C:\\Users\\13296\\Java code\\basic-code3\\JHC\\watermelon\\fgm");
        //为什么路径分隔符两个\\ \在Java里也有自己特殊的含义表示转义字符
        //如果是"C:\Users\13296\Java code\basic-code3\JHC\watermelon\fgm"的话
        //他的\不是表示路径分隔符 表示的是转义U 1 J b J w f
        // \\表示前面的\是转义字符 把后面的\变成普通的字符

    }
}
