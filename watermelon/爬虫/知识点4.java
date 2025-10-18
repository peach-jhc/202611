package 爬虫;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 知识点4 {
    public static void main(String[] args) {
        //有条件的爬取
        //文本:wonfnv我日你妈mJava,和taidnpJava1不知道呢Java2而且有个傻逼Java3伱幺姑婆没穿摇裤Java4儿Java17Java8Java11
        //要求1:爬取版本号为1234 11 8 17的Java文本 只要Java    不显示版本号
        //要求2:爬取版本号为1 2 3 4 8 11 17的正确文本 :Java17
        //要求3:爬取除版本号为 2 3 4的Java文本
        String wb="wonfnv我日你妈mJava,和taidnpJAv" +
                "a1不知道呢Java2而且有个" +
                "傻逼Java3伱幺姑婆没穿摇裤Java4儿Java17Java8Java11";
        //这里的问号就理解为前的数据Java后面的=在Java后面要跟随的数据,但是获取只获取?前面的数据
        String regex1="((?i)Java)(?=1|2|3|4|11|8|17)";//满足要求1
        String regex2="((?i)Java)(11|17|3|4|1|8|2)";//满足要求2
        String regex3="((?i)Java)(?:17|3|11|2|8|1|4)";//满足要求2
        String regex4="((?i)Java)(?!2|3|4)";//满足要求3
        Pattern compile = Pattern.compile(regex4);
        Matcher matcher = compile.matcher(wb);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }

    }
}
