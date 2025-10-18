package 不可变集合;

public class 知识点103 {
    public static void main(String[] args) {
        /*
        * 抛出处理
        * throws:写在方法定义处,表示声明一个异常,告诉调用者,使用本方法可能有哪些异常
        * 编译时异常:必须要写
        * 运行时异常:可以不写
        * public void 方法名() 异常类名1,异常类名2,异常类名3...{}
        *
        *
        *
        * throw:写在方法里面,结束方法
        * 手动抛出异常对象,交给调用者,方法中下面的代码不再执行了
        * public void 方法名(){throw new 异常();}
        //这俩关键字可以用在同一个方法里
        * */

        int[]arr={1,2,3,4,5,6,7,8,9,10} ;
        int max = 0;
        try {
            max = getMax(arr);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("索引越界");
        }catch (NullPointerException e) {
            System.out.println("空指针异常");
        }
        System.out.println(max);

        System.out.println("看看我执行了吗?");


    }
    public static int getMax(int[]arr) /*throws ArrayIndexOutOfBoundsException
            ,NullPointerException*/{
        if(arr==null) {
            //数组为null 创建空指针异常抛出
            throw new NullPointerException();
        };

        if(arr.length==0) {
            //长度为0的数组
            throw new ArrayIndexOutOfBoundsException();
        }
        int max = arr[0] ;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i] ;
            }
        }return max;
    }
}
