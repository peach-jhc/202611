package 常用API;

import java.util.Calendar;
import java.util.Date;

public class 知识点7 {
    public static void main(String[] args) {
        //calendar类中的set方法
        //可以修改日历中的年月日等等

        Calendar instance = Calendar.getInstance();
        Date date = new Date(0);
        instance.setTime(date);
        System.out.println(instance.get(Calendar.YEAR));//1970
        instance.set(Calendar.YEAR, 2001);//把日历改为2001年
        System.out.println(instance.get(Calendar.YEAR));
        instance.set(Calendar.MONTH,11);
        System.out.println(instance.get(Calendar.YEAR)+"年"+(instance.get(Calendar.MONTH)+1)+"月");
  




    }
}
