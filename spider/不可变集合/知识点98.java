package 不可变集合;

public class 知识点98 {
    public static void main(String[] args) {
        //4.如果try中遇见问题,那么try下面的代码还会只是么?
        //try下面代码不执行了,直接跳转到catch中,执行catch里的代码
        //catch抓不住 Jdk会交给虚拟机处理
        int[]arr={1,2,3,4,5,6,7,8,9};
        try{ System.out.println(arr[9000000]);//索引越界ArrayIndexOutOfBoundsException
            System.out.println("r看看我执行了么 try里面的");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("索引越界");
        }
        System.out.println("看看我执行了吗?");

    }
}
