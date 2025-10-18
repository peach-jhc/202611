package 不可变集合;

public class 知识点97 {
    public static void main(String[] args) {
        //3.如果rty中遇见了问题,没被捕获,代码怎么执行?
        //JDK默认帮你处理了异常 try体系白写
        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(0/0);//算数异常算数异常ArithmeticException


        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("索引越界");
        }
        System.out.println("看看我执行了吗?");












    }
}
