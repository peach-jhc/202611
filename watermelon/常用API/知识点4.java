package 常用API;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class 知识点4 {
    public static void main(String[] args) throws ParseException {
        //我出生年月日为2001年07月27日 请用字符串展示这个时间,且转换为2001/07/27

        //1.通过2001年07月27日解析 解析成一个Date对象
        String str="2001年07月27日";
        //2.解析
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
        Date parse = sdf.parse(str);
        //3.格式化
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy/MM/dd");
        String format = sdf1.format(parse);
        System.out.println(format);



    }
}
