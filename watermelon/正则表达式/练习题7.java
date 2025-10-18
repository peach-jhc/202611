package 正则表达式;

public class 练习题7 {
    public static void main(String[] args) {
        //练习1:要求:大些小字幕,数字,下划线一共4-16位
        //练习2:写身份证1.钱17任意数字第一位不是0最后x或者X
        //练习1:2.按严格身份证要求来写

        //练习1:要求:大些小字幕,数字,下划线一共4-16位
        String regex1="\\w{4,16}";//easy!

        //练习2:写身份证1.钱17任意数字最后x或者X
        String regex2="[1-9]\\d{16}(\\d|x|X)";//记的小括号和或者
        String regex3="[1-9]\\d{16}[\\dxX]";
        System.out.println("511681200107272814".matches(regex2));
        System.out.println("511681200107272814".matches(regex3));
        System.out.println("<----------------------------------------------->");
        //忽略大小写的方式
        String regex4= "(?i)abc";//表示在匹配的时候忽略aBC的大小写
        System.out.println("ABc".matches(regex4));
        String regex5= "a(?i)bc";//a必须小写 忽略bc的大小
        System.out.println("Abc".matches(regex5));
        String regex6= "a((?i)b)c";//ac必须小写 B忽略小大
        System.out.println("abc".matches(regex6));
        //实战身份证简写
        String regex7= "[1-9]\\d{16}(\\d|(?i)x)";
        System.out.println("511681200107272814".matches(regex7));
        //身份证号码的严格校验:
        //在比较难的时候写正则:按照正确的数据才分开 找每一部分规律 再把每一部分正则拼写一起
        //1.前面六位:第一位不能0 后面五位数都行 表示身份,市区,派出所信息--"[1-9]\\d{5}"
        //2.年:18 19 20只能这三个 表示19世纪20世纪21世纪 后半段两位数都行--"(18|19|20)\\d{2}"
        //3.月份:01-09 10-12--"(0[1-9]|1[0-2])"
        //4.日期:01-09 10-19 20-29 30-31--"(0[1-9]|[12]\\d|3[01])"
        //后面四位:前三位任意数字最后一位可以是数字也可以是X或者x --"\\d{3}(\\d|(?i)x)"

        System.out.println("<----------------->");
        String regex8= "[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}(\\d|(?i)x)";
        System.out.println("511681200107272814".matches(regex8));

    };
}
