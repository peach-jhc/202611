package 正则表达式;

public class 知识点2 {
    public static void main(String[] args) {
        //正则表达式作用2
        //在一段文本中查找满足要求的内容

        //[abc]字符里面的只能abc 且只能出现一次
        //[^abc]^表示取反 表示出了abc之外的字符
        //[a-zA-Z] 表示范围a-z A-Z,字符串出现的范围只要是在这两个范围内都行
        //[a-d[m-p]]表示a-d或者m-p和上面的意思一样 字符串只要是在a-d或者m-p都可以
        //[a-z&&[def]]表示取交集 既要满足a-z又要满足def(就只有def了)
        //[a-z&&[^bc]]表示a-z这个范围去掉bc两个字符 等同于[ad-z] 表示a-z而且d-z之间的
        //[a-z&&[^m-p]]表示a-z除去了m-p之外的字符 等同于[a-lq-z]

         //只能是abc 且只能出现一个
        System.out.println("a".matches("[abc]"));//true 因为只有一个a
        System.out.println("z".matches("[abc]"));//false 因为z不是a不是b不是c
        System.out.println("ab".matches("[abc]"));//false 因为ab出现了两个集合里的
        System.out.println("ab".matches("[abc][abc]"));//true 从左到右一个一个去匹配的
        System.out.println("......");
        //不能出现abc
        System.out.println("a".matches("[^abc]"));//false a在abc这个范围里
        System.out.println("z".matches("[^abc]"));//true z不在abc这个范围里
        System.out.println("zz".matches("[^abc]"));//一个大括号一个字符 后面这个z没匹配的 直接false
        System.out.println("zz".matches("[^abc][^abc]"));//true 都匹配上了且满足了
        System.out.println("......");
        //a到z A到Z
        System.out.println("a".matches("[a-zA-Z]"));//true a在区间范围 且满足
        System.out.println("z".matches("[a-zA-Z]"));//true
        System.out.println("zz".matches("[a-zA-Z]"));//false 第一个匹配且满足 第二个没匹配直接false
        System.out.println("zz".matches("[a-zA-Z][a-zA-Z]"));//true 都匹配都满足
        System.out.println("0".matches("[a-zA-Z]"));//false 匹配没满足
        System.out.println("......");
        //a到d m到p(和上面一样 只是后面的范围加了个[]看起来舒服)
        System.out.println("a".matches("[a-d[m-p]]"));//true 匹配且满足
        System.out.println("z".matches("[a-d[m-p]]"));//false 匹配不满足
        System.out.println("......");
        //a到z和def的交集 为def
        System.out.println("v".matches("[a-z&&def]"));//false
        System.out.println("v".matches("[a-z&def]"));//true 细节:&&是求两个集合的交集 &表示的简单的且符号没任何意义 只是表示这个符号
        System.out.println("&".matches("[a-z&def]"));//true 因为集合包含了&符号
        System.out.println("&".matches("[a-z&&def]"));//false 因为&&表示集合交集 集合里面没"&",所以匹配不满足
        System.out.println("......");
        //a-z非bc的交集:[a-z&&[^bc]] ==[ad-z]
        System.out.println("a".matches("[a-z&&[^bc]]"));//true 匹配且满足
        System.out.println("b".matches("[ad-z]]"));//false 匹配不满足
        System.out.println("......");
        //a-z且移出m-p:[a-z&&[^m-p]]==[a-lq-z]
        System.out.println("a".matches("[a-z&&[^m-p]]"));//true 匹配且满足
        System.out.println("m".matches("[a-z&&[^m-p]]"));//false 匹配不满足
        System.out.println("m".matches("[a-lq-z]"));//false 匹配不满足

    }
}
