package IO流;

public class 知识点11 {
    public static void main(String[] args) {
        /*


        计算机存储规则:英文--->ASCLL(数字)-->转为2进制-->补码到八位-->存储
        * 但是汉字2个字节表示一个汉字  我们简体中文的windows操作系统用GBK表(ANSI)
       Unicode万国码:
        *
        *
        * */

        /*GBK字符集:兼容ASCll表
        * 一个汉字使用两个字节去存储
        * 汉字最高位一定是1开头的 英文一定是0开头的
        *
        *
        * */


        /*
        *
        * Unicode:万国码,兼容ASCll
        * UTF-8(Unicode字符集的一种编码方式):英文1字节 中文3字节
        * 中文111 10 10 开头 :第一个字节转十进制是负数
        * 英文0开头:转十进制是正数
        *
        *
        *
        *
        *
        *
        *
        *
        *
        * */
    }
}
