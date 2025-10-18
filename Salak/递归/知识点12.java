package 递归;

public class 知识点12 {
    public static void main(String[] args) {
        //利用递归求1~100之间的和

        //大问题拆小问题
        //1~100=100+(1~99)
        //1~99=99+(1~98)
        //..
        //1~2=2+(1~1)
        //1~1=1(递归的出口)
        System.out.println(getSum(100));
    }

    public static int getSum(int num){
        if(num==1){
            return 1;
        }
        return num+getSum(num-1);
    }
}
