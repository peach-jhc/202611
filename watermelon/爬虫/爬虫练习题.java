package 爬虫;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class 爬虫练习题 {
    public static void main(String[] args) {
        //把下面文本中的电话,邮箱,手机号,热线都爬出来
    /*
     来heima程序员学Java
     电话:18512516758 , 18512508907
     邮箱:boniu@itcast.cn
     座机:01036517895,010-98951256
     邮箱:bozai@itcast.cn
     热线:400-618-9090,400-618-4000,4006184000,4006189090
     */
        String str="电话:18512516758 , 18512508907\n" +
                "     邮箱:boniu@itcast.cn\n" +
                "     座机:01036517895,010-98951256\n" +
                "     邮箱:bozai@itcast.cn\n" +
                "     热线:400-618-9090,400-618-4000,4006184000,4006189090";
        Pattern compile = Pattern.compile("(1[0-9]{10})|([a-zA-Z]+@[a-zA-Z]{2,7}\\.cn)|(0\\d{2,3}-?[1-9]{4,9})|(400-?[1-9]\\d{2}-?[1-9]\\d{3})");
        Matcher matcher = compile.matcher(str);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
