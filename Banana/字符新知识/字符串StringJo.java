package 字符新知识;

import java.util.StringJoiner;

public class 字符串StringJo {
    public static void main(String[] args) {
        //Stringjoiner和StringBuilder一样都是容器
        //都能改,它就是进阶的StringBuilder
        //注意:没空参 构造
        //public StringJoiner(间隔符号)
        //public StringJoiner(间隔符号,开始符号,结束符号)

        StringJoiner sj = new StringJoiner("...");
        sj.add("AAA").add("BBB").add("CCC").add("DDD");
        System.out.println(sj.toString());
        StringJoiner sj2 = new StringJoiner("...","{","}");
        sj2.add("AAA").add("BBB").add("CCC").add("DDD");
        System.out.println(sj2.toString());
        int x=sj2.length();//所有字符的总个数
        System.out.println(x);
        String str=sj2.toString();
        System.out.println(str);
    }
}
