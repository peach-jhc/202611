package 爬虫;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 知识点1 {
    public static void main(String[] args) {
        //爬虫就是找到符合要求的东西  本地的或网络的

        //给一段文字 然后爬取里面所有的"JavaXX"
        //Pattern:表示正则表达式对象 通过静态方法Pattern.compile()去获取
        //Matcher:文本匹配器 作用是按照正则表达式的规则去读取字符串,从头开始读取
        //在大串中找到符合规则的子串
        String str= "Java我日你妈Java2我日你婆婆Java4我日你祖祖Java我日你三姨婆Java17我替你幺外婆Java22我日你姐";
        //用循环改进
        //1.先获取正则表达式对象
        Pattern compile = Pattern.compile("Java\\d{0,2}");
        //2.获取文本匹配器对象 拿着m去读取str 找到符合规则的对象
        Matcher m = compile.matcher(str);
        //3.利用循环去操作
        while (m.find()) {
            System.out.println(m.group());
        }


    }
    private static void method(String Java){
        //爬虫就是找到符合要求的东西  本地的或网络的

        //给一段文字 然后爬取里面所有的"JavaXX"
        //Pattern:表示正则表达式对象 通过静态方法Pattern.compile()去获取
        //Matcher:文本匹配器 作用是按照正则表达式的规则去读取字符串,从头开始读取
        //在大串中找到符合规则的子串

        //获取文本
        String str="Java我日你妈Java2我日你婆婆Java4我日你祖祖Java我日你三姨婆Java17我替你幺外婆Java22我日你姐";
        //获取正则表达式对象
        Pattern compile = Pattern.compile("Java\\d{0,2}");
        //获取文本匹配器对象
        Matcher matcher = compile.matcher(str);
        //matcher:文件匹配器对象 compile:匹配规则 Java:大串
        //文本匹配器要在大串中找到符合贵州的匹配对象
        //拿着文本匹配器重头开始读去 有返回true 没返回false 在底层记录子串的起始索引和结束索引+1
        boolean b = matcher.find();//比如第一个0,4

        //这个方法会根据find方法记录的索引进行字符串的截取
        //subString(起始索引,结束索引):包头不包尾
        //(0,4)索引 但是不包含4索引
        //会把截取的小串进行返回
        String group = matcher.group();
        System.out.println(group);
        //第二次调用find的时候它继续读取之后的内容
        //读取到第二个满足要求的子串,方法会继续返回true
        //且把第二个子串的起始索引和结束索引+1进行记录
        boolean b1 = matcher.find();
        //第二次调用group方法的时候,会根据find方法记录的索引再次截取且返回
        String group1 = matcher.group();
        System.out.println(group1);
    }
}
