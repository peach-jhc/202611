package 不可变集合;

public class 知识点94 {
    public static void main(String[] args) {
        //2.自己处理(捕获异常)
        //格式:try{ 可能出现异常的代码 } catch(异常类名 变量名){异常的处理代码}
        //好处:当代码出现异常,程序会继续往下运行

        int []arr={1};

        try{
            //可能出现异常的代码
            System.out.println(arr[100]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("索引越界了!!!!!!!!!");
        }


        System.out.println("看看我执行了吗?");//执行

        /*过程:先执行外面代码,然后执行try里面的,如果出异常了,程序会自动创建
        一个ArrayIndexOutOfBoundsException对象,拿着这个对象去到catch
        参数比较,看是否可以接受这个对象,如果可以被接受,那么就表示这个异常被
        捕获,这个时候就执行catch里面的代码,然后只是try...catch下面的代码
       */


    }









}
