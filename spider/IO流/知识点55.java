package IO流;

import java.io.PrintStream;

public class 知识点55 {
    public static void main(String[] args) {
        //获取打印流对象,此打印流由虚拟机启动的时候创建,默认指向控制台
        //特殊打印流,系统中标准输出流 是不能关闭的 是唯一的
        PrintStream ps = System.out;
        //拿着对象去打印方法println
        //自动换行 自动刷新
        ps.println("吉航程");

        ps.close();
        System.out.println("你好你好");//打印不了了

        //小结
        /*
        * 打印流有几种?各自有什么特点?
        * 两种,有字节打印流和字符打印流
        * 特点是不能操作数据源,只能操作目的地
        * 简单来说只能读不能写出
        *
        * 字节打印流:默认自动刷新,特有println自动换行自动刷新
        * 字符打印流:刷新需要开启,特有println自动换行自动刷新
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
