package math;

public class 练习题2 {
    public static void main(String[] args) {
        //判断是否是一个质数
        //以前的方法要遍历num-2次 现在不用了
        //现在只需要看他是否可以被它平方根以下的数整除
        System.out.println(isPrime(997));
        //自幂数:几位数 拿出来 x的几位数次方 相加 看是不是等于啊本身
        //要求:统计三位数一共有几个水仙花数
        System.out.println(shuixianhua());
        //判断有几个四叶玫瑰数
        System.out.println(siyemeigui());


    }//判断是否为质数的方法
    public static  boolean isPrime(int n) {
        int count=0;
        for (int i = 2; i <=Math.sqrt(n); i++) {
            count++;
            if (n % i == 0) {
                return false;
            }
        }
        System.out.println(count);    return true;
    }
    //判断有几个水仙花数 是那些
    public static int shuixianhua() {
        int count=0;
        for (int i = 100; i <= 999; i++) {
            int ge=i%10;
            int shi=i/10%10;
            int bai=i/100%10;
            if(Math.pow(ge,3)+Math.pow(shi,3)+Math.pow(bai,3)==i){
                System.out.println(i);
                count++;
            }
        }return count;
    }//判断有几个四叶玫瑰数 有哪些
    public static int siyemeigui() {
        int count=0;
        for (int i = 1000; i <= 9999; i++) {
            int ge=i%10;
            int shi=i/10%10;
            int bai=i/100%10;
            int qian=i/1000%10;
            if(Math.pow(ge,4)+Math.pow(shi,4)+Math.pow(bai,4)+ Math.pow(qian,4)==i){
                System.out.println(i);
                count++;
            }
        }return count;
    }

}
