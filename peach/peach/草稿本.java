import java.util.Scanner;

public class 草稿本 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("录入一个数字吧");
        int n = sc.nextInt();
        boolean flag = true;
        int b=2;
        while (b<n) {
            if (n%b==0) {
                System.out.println("他不是一个质数哦");break;
            }b++
                    ;
            if(b==n){
                System.out.println("他是一个质数");
            }
        }
    }
}
