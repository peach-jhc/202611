package 不可变集合;

public class 知识点96 {
    public static void main(String[] args) {
        //2.如果try中遇见多个问题,代码怎么执行?
        //写多个catch与try一一对应,(下面的写法是错的)
        // 一个try只能找一个问题 找到了就不管try下面其他代码了(异常中断机制)
        // 且异常的父类必须写在最下面,因为Java多态,如果写在上面
        //一抓一个准又抓不准
        //了解:在JDK7以后我们可以在catch中同时捕获多个异常,中间|隔开

        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(0/0);//算数异常算数异常ArithmeticException
            System.out.println(arr[100]);//索引越界ArrayIndexOutOfBoundsException
            System.out.println(0/0);//算数异常算数异常ArithmeticException

        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("索引越界");
        }catch( ArithmeticException e){
            System.out.println("算数异常");
        }
        System.out.println("看看我执行了吗?");




















    }
}
