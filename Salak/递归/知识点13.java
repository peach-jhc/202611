package 递归;

public class 知识点13 {
    public static void main(String[] args) {
        //用递归求!!!!!
        //用递归求5的阶乘且打印
        //5*4*3*2*1
        //5!=5*4!
        //4!=4*3!
        //..
        //1!=1
        System.out.println(getsum(5));
    } 
    public static int getsum(int sum){
        if(sum==1){return 1;}
        return sum*getsum(sum-1);
    }
}
