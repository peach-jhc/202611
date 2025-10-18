package 常用API;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class 知识点3 {
    public static void main(String[] args) throws ParseException {
        //SimpleDateForat类
        //  format()格式化: 把时间调成自己喜欢的格式  它将一个 Date 对象转换为一个指定格式的字符串。
        //  parse()解析: 把字符串表示的时间变成Date对象  用于将字符串解析为一个 Date 对象


        //空参构造:默认格式
        //代参构造:指定格式
        extracted();
        extracted1();


    }

    private static void     extracted1() throws ParseException {
        //1.定义字符串表示时间
        String str="2024/10/22 22.22.22";
        //2.利用代参构造创建SimpleDateFormat对象
        //细节:创建对象的格式要和字符串的格式完全一致
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH.mm.ss");
        Date date = sdf.parse(str);
        //3.打印结果 Date类的对象本来就是日期 直接输入Date
        System.out.println(date);
    }

    private static void extracted() {
        //空参 默认格式2024/10/22
        SimpleDateFormat sdf = new SimpleDateFormat();
        Date date = new Date();
        String format = sdf.format(date);
        System.out.println(format);
        //代参 指定格式
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy年MM月dd日 HH时mm分ss秒 E");
        Date date1 = new Date();
        String format1 = sdf1.format(date1);
        System.out.println(format1);
    }


}
