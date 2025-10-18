package 字符新知识;

public class 字符串的原理 {
    public static void main(String[] args) {
        //如果没变量参与,都是字符串直接相加, 编译之后就是拼接的结果, 会直接复用串池的字符串
        //如果有变量参与,每拼接一行代码,都会在内存中创建新的字符串,浪费内存
        //如果用StringBuilder拼接 那么就只会用一个容器StringBuilder,可以节约内存,且不会爆炸无限放的
        //其实也有上限 只是是intMax  你也用不了那么大 所以可以理解成无限大

        //StringBuilder原理:
        //容量:默认16 能放多少
        //长度:实际上放了多少
        //如果一次性放大于16的字符,那么它会自动扩容 容量为16*2+2 第二组容量为34
        //如果放入字符还大于34 那么它还会自己加容量  比如放入36个字符 它就会在34+2 达到36
        StringBuilder stringBuilder=new StringBuilder();
        System.out.println(stringBuilder.capacity());//容量：16
        System.out.println(stringBuilder.length());//长度:0
        System.out.println("================================");
        StringBuilder stringBuilder1=new StringBuilder();
        stringBuilder1.append("abcdefgh");
        System.out.println(stringBuilder1.capacity());//16
        System.out.println(stringBuilder1.length()) ;//8
        System.out.println("================================");
        StringBuilder stringBuilder2=new StringBuilder();
        stringBuilder2.append("abcdefghijklmnopqrstuvwxyz");
        System.out.println(stringBuilder2.capacity());//34
        System.out.println(stringBuilder2.length()) ;//26
        System.out.println("================================");
        StringBuilder stringBuilderstringBuilder3=new StringBuilder();
        stringBuilderstringBuilder3.append("abcdefghijklmnopqrstuvwxyz0123456789");
        System.out.println(stringBuilderstringBuilder3.capacity());//36
        System.out.println(stringBuilderstringBuilder3.length()) ;//36
    }
}
