package AIP;

public class StringDemo1 {
    public static void main(String[] args) {
        //1.使用直接赋值方式获取字符串
        String s1="abc";
        System.out.println(s1);
        //2.使用new的方式获的字符串
        //2.1空参构造
        String s2=new String();
        System.out.println("@"+s2+"!");
        //2.2传递一个字符串,根据传递这个创建新的一个(了解就行)
        String s3=new String("abc");
        System.out.println(s3);
        //2.3传递一个字符数组,根据字符数组的内容再创建一个新的字符串
        char[]chs={'a','b','c'};
        String s4=new String(chs);
        System.out.println(s4);
        //需求 我要修改adc变成qbc
        //abc---{'a','b','c'}---{'q','b','c'}---qbc(掌握)

        //2.4传递一个字节数组,根据字节数组的内容再创建一个新的字符串
        //byte类型的数组就是 字节数组
        //应用场景⬇️
        //在网络中传输的数据都是字节信息,我们一般把字节信息转换成字符串(掌握)
        byte[] bys={91,92,93,94,95,96};
        String s5=new String(bys);
        System.out.println(s5);




    }
}
