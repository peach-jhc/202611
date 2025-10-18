package 爬虫;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 知识点5 {
    public static void main(String[] args) {
        //贪婪爬取:在爬取数据的时候尽可能多获取数据
        //非贪婪爬取:反之
        //默认爬取是贪婪
        /*文本:
        abbbbbbbbbbbbbbbbbbbbbbbbaaaaaaaaaaaaaaaaaaa
        * */
        //需求1:按照ab+方式爬取ab,尽量多获的b(贪婪爬取)
        //需求2:按照ab+方式爬取ab,反之(非贪婪爬取)
        String wb="abbbbbbbbbbbbbbbbbbbbbbbbaaaaaaaaaaaaaaaaaaa";
        String regex="ab+";//贪婪
        String regex1="ab";//非贪婪
        Pattern compile = Pattern.compile(regex);
        Matcher matcher = compile.matcher(wb);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
