package 不可变集合;

public class 知识点100 {
    public static void main(String[] args) {

        //(了解)toString():返回此可抛出的简短描述
        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(0/0);//算数异常算数异常ArithmeticException
        }
        catch( ArithmeticException e){
            String string = e.toString();
            System.out.println(string);//java.lang.ArithmeticException: / by zero
        }
        System.out.println("看看我执行了吗?");
    }
}
