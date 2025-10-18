package IO流;

public class 知识点51 {
    public static void main(String[] args) {
        //字节打印流

        //构造方法:
        //PrintStream(OutputStream/File/String):关联字节输出流/文件/文件路径
        //PrintStream(String fileName,Charset charset):指定字符编码
        //PrintStream(OutputStream out,boolean autoFlush):自动刷新(底层没有缓冲区 开不开一样)
        //PrintStream(OutputStream out,boolean autoFlush,String encoding):指定字符编码且自动的刷新

        //成员方法:
        //常规:write(int b):常规方法:规则和之前一样 讲指定的字节输出


        //特有:printLn():打印任意数据 自动刷新 自动换行
        //特有:print():打印任意数据 自动刷新
        //特有:printf():带有占位符的打印语句,不换行
        //特有方法可实现数据原样写出



    }
}
