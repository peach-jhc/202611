import java.util.Scanner;

public class 逢七过喝酒游戏 {
    public static void main(String[] args) {
        //任意输入一个数字作为开始数字 往下数数 遇到含7或者为7的倍数就跳过 无限循环
        Scanner sc = new Scanner(System.in);
        System.out.println("写一个数字");
        int n = sc.nextInt();
        int m=n;
        while(true){
            int ge=m%10;
            int shi=m/10%10;
            int bai=m/100%10;
            m++;
            if(m>=10000){break;}
            if(ge==7||shi==7||bai==7||m%7==0){


                System.out.println("过");continue;}
            System.out.println(m);


    }}
}
