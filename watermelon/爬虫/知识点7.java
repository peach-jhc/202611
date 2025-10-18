package 爬虫;

public class 知识点7 {
    public static void main(String[] args) {
        //分组:正则表达式中 每组都有组号 
        // 组号规则:1.从1开始连续不间断  2.已左括号为基准最左边第一组 以此类推
        
        //捕获分组练习:就是把其中一组的数据捕获出来再使用一次
        //需求1:判断一个字符串的开始字符和结束字符是否一样?(只考虑一个字符)a吉航程a
        //\\组号表示把第x组的内容再拿出来用一次
        String regex1="(.).+\\1";
        System.out.println("a吉航程a".matches(regex1));
        System.out.println(".........1");
        //需求2:判断一个字符串的开始字符和结束字符是否一样?(可以有多个字符)abc吉航程abc
        String regex2="(.+).+\\1";
        System.out.println("abc吉航程abc".matches(regex2));
        System.out.println("abcccccc吉航程abcccccc".matches(regex2));
        System.out.println(".........2");
        //判断一个字符串的开始字符和结束字符是否一样?(开始部分内部每个字符也需要一致)aaa123aaa
        //看见一致就要用到捕获分组了
        // String regex3="(.)\\1*.+"; //解析:(.)表示第一个字符任意 \\1:把首字母拿出来再使用 *作用于\\1表示后面重复的内容出现0次或多次
        String regex3="((.)\\2*).+\\1";
        System.out.println("hhhhhhhhhhhhhhh1hhhhhhhhhhhhhhh".matches(regex3));
        System.out.println(".........3");
        //捕获分组:内部 \\组号
        //捕获分组:外部 $组号
        /*wb:我日日日日日日日日日你妈妈妈妈妈妈
        替换为:我日你妈
        * */
        String wb="我日日日日日日日日日你妈妈妈妈妈妈";
        System.out.println(wb.replaceAll("(.)\\1+", "$1"));

        //(.)表示第一个是任意字符且把它看做一组
        // \\1+表示第一个字符再次出现至少1次
        //$1表示把第一组的内容再拿出来用 这里是替换用 在外面用$$$$$$$
    }
}
