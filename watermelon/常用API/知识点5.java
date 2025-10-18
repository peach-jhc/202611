package 常用API;

import java.util.Date;

public class 知识点5 {
    public static void main(String[] args) {
        //秒杀时间小练习
        /*
         * 肯德基秒杀一折时间:2025/1/1 00/00/00--2025/1/1 00/10/00
         * 小明下单时间2025/1/1 00/01/00  小红2025/1/1 00/11/00
         * 用代码说明他们秒杀上了么
         * */

        long x = 55 * 365 * 24 * 60 * 60 * 1000;//秒杀开始时间毫秒
        long y = 55 * 365 * 24 * 60 * 60 * 1000 + 10 * 60 * 1000;//秒杀结束时间毫秒
        long p = 55 * 365 * 24 * 60 * 60 * 1000 + 60 * 1000;//小明下单时间
        long z = 55 * 365 * 24 * 60 * 60 * 1000 + 60 * 11 * 1000;//小红下单时间毫秒
        long start = new Date(x).getTime();
        long end = new Date(y).getTime();
        long xm = new Date(p).getTime();
        long xh = new Date(z).getTime();

        if (xm > start && xm < end) {
            System.out.println("小明抢到肯德基秒杀一折");
        } else {
            System.out.println("小明没抢到肯德基秒杀一折");
        }
        if (xh > start && xh < end) {
            System.out.println("小红抢到肯德基秒杀一折");
        } else {
            System.out.println("小红没抢到肯德基秒杀一折");
        }


    }
}
