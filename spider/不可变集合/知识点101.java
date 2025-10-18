package 不可变集合;

public class 知识点101 {
    public static void main(String[] args) {
        //(掌握))printStackTrace():把异常的错误信息打印在控制台
        /*System.err.println();
       红色字体打印1,2的结果 还包含了位置 但是不影响后面程序的运行*/
        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(0/0);//算数异常算数异常ArithmeticException
        }
        catch( ArithmeticException e){
         e.printStackTrace();//和报错一样 但是不影响后面程序的运行
        }
        System.out.println("看看我执行了吗?");
    }
}
