package 包装类;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Scanner;

public class 知识点8 {
    public static void main(String[] args) throws ParseException {
        //请用代码实现计算你活了好多天(JDK7和JDK8各写一种)

        //JDK7:要对时间计算或者判断 都要要先获得当前时间的毫秒值 再计算
        extracted();
        extracted1();

    }

    private static void extracted1() {
        //JDK8思路
        //用ChronoUnit类方法就行了
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您出生的年月日 格式Xxx年Xxxx月XXXX日");
        String brithday = sc.nextLine();
        String string = brithday.replaceAll("年", "-").replaceAll("月", "-").replaceAll("日", "-");
        String[] split = string.split("-");
        int x=Integer.parseInt(split[0]);
        int y=Integer.parseInt(split[1]);
        int z=Integer.parseInt(split[2]);

        LocalDate birthday=LocalDate.of(x,y,z);
        LocalDate now = LocalDate.now();
        System.out.println("您已经活了"+ChronoUnit.DAYS.between(birthday, now)+"天");
    }

    private static void extracted() throws ParseException {
        //JDK7思路
        //思路 计算出生年月日的毫秒值 然后计算现在的毫秒值
        //做减法 得到毫秒值 再通过计算得到天数
        System.out.println("输入你的出生年月日 格式XXX年XX月XX日");
        Scanner sc = new Scanner(System.in);
        String birthday  = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
        Date parse = sdf.parse(birthday);
        long time = parse.getTime();
        long l = System.currentTimeMillis();
        long l1 = l - time;
        System.out.println("您活了"+l1/1000/60/60/24+"天");
    }
}
