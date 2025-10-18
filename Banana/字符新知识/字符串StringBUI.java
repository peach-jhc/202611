package 字符新知识;

public class 字符串StringBUI {
    public static void main(String[] args) {
        //StringBuilder可以看作一个容器 它里面的内容可以改变
        //提高字符串操作效率
        //空参构造public StringBuilder();
        //有参数构造public StringBuilder(String str);

        StringBuilder sb = new StringBuilder("sb");
        System.out.println(sb);//属性值不是地址值
        //添加方法:.append
        /*sb.append("1");
        sb.append("1.7");
        sb.append("false9");*/
        sb.append("1").append("1.7").append("false9");//链式编程
        System.out.println(sb);
        //反转方法:.reverse
        sb.reverse();
        System.out.println(sb);
        //获取长度:.length
        int len=sb.length();
        System.out.println(len);
        //sb只是容器 用toString变回字符串
        String str=sb.toString();//变回字符串
        System.out.println(str);
    }
}
