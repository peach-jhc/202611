import java.util.Scanner;

public class 自己写的测试回文数 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("写一个数字用来判断");
        int n = sc.nextInt();
        int temp=n;
        int sum=0;
        while(n!=0){
            int ge=n%10;
            sum=sum*10+ge;
            n=n/10;

        }
        System.out.println(sum);
        System.out.println(temp);
        if(sum==temp){
            System.out.println("true");}else{
                System.out.println("false");
            }



    }
}
