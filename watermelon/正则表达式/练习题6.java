package 正则表达式;

public class 练习题6 {
    public static void main(String[] args) {
        //验证手机号:18090277177 180902771777 13056552881  01234567891
        //心得:拿着一个正确的数据从左到右依次去写
        String regex1 = "1[3-9]\\d{9}";//分成三部分
        //1表示第一位只能是 [3-9]表示第二位数子只能3-9
        //\\d{9}表示任意数字 但是必须满足9次
        System.out.println("18090277177".matches(regex1));//true
        System.out.println("180902771777".matches(regex1));//false
        System.out.println("13056552881".matches(regex1));//true
        System.out.println("01234567891".matches(regex1));//false
        System.out.println("..........." );
        //验证座机号码的错对:028-1234567 099-234567 123-7744332 01455558889
        //一样的分为三部分
        // 1.区号:0开头的 可以3位 也可以4位--->"0\\d{2,3}"
        // 2.-:可以出现 可以不出现 出现只能占一位--->"-?"
        // 3.5-10位且第一位不能是0开头--->"[1-9]\\d{4,9}"
        String regex2 = "0\\d{2,3}-?[1-9]\\d{4,9}";
        System.out.println("028-1234567".matches(regex2));//true
        System.out.println("099-234567".matches(regex2));//true
        System.out.println("123-7744332".matches(regex2));//fasle
        System.out.println("01455558889".matches(regex2));//true
        System.out.println("...........");
        //验证邮箱号码的错对:1329643709@qq.com mirfw@qq.com mirenfawei0727@gmail
        //思路:三部分
        //@左边:可以字母 可以数组 可以下划线 至少有一个字符的 --->"\\w+"
        //@只能出现一次 --->@
        //第三部分:3.1 点左边的 大小写全字母和全数字最多6次最少两次--->"\\w&&[^_]{2,6}"
        // 3.2 ----->\\.
        //3.3 大小写字母 [a-zA-Z]{2,3}
        //woo们可以把3.2好3.3看成一组 小括号括起来可以出现一次或两次---->"(\.[a-zA-Z]{2,3}){1,2}"
        String regex3 = "\\w+@[\\w&&[^_]]{2,6}(\\.[a-zA-Z]{2,3}){1,2}";
        System.out.println("1329643709@qq.com".matches(regex3));
        System.out.println("mirfw@qq.com".matches(regex3));
        System.out.println("mirenfawei0727@gmail.com".matches(regex3));
        //在实际开发中 我们程序员很少自己去写正则表达式
        //一般AI一个类似的 然后自己去改成公司要求的就行

        //我安装了一个插件 ALT+A \变\\ 前后删一个来两个
        String regex4="([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d";
        System.out.println("23:59:59".matches(regex4));

    }
}
