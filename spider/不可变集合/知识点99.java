package 不可变集合;

public class 知识点99 {
    public static void main(String[] args) {
        /*
        * throwable的成员方法
        *(了解)getMessage():返回此throwable的详细消息字符串
        *(了解)toString():返回此可抛出的简短描述
        *(掌握))printStackTrace():把异常的错误信息打印在控制台
        * */




         //(了解)getMessage():返回此throwable的详细消息字符串
        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(0/0);//算数异常算数异常ArithmeticException
        }
       catch( ArithmeticException e){
           String message = e.getMessage();
           System.out.println(message);//  / by zero
       }
        System.out.println("看看我执行了吗?");







    }
}
