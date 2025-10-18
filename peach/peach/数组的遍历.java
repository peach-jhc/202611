public class 数组的遍历 {
    public static void main(String[] args) {
        //数组遍历:将数组全部内容取出,可以打印啊求和啊判断啊 等等的操作

        //1.定义一个数组
        int[] arr = {1, 2, 3, 4, 5,};
        //2.获取所有元素
       /*
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);
        */

        /*
        //利用循环改进代码
        //开始条件0
        //结束条件4(最大索引) 数组长度-1
        for (int i = 0; i <= 4; i++) {
            //i=0,1,2,3,4,
            System.out.println(arr[i]);

        }
         */

        //继续改进,在java中 有一个数组长度length
        //调用方式:数组名.length
       //  System.out.println(arr.length);

        //最终遍历代码
        for (int i = 0; i <arr.length; i++) {
            //i=0,1,2,3,4,
            System.out.println(arr[i]);

        }

        //扩展
        //自动快速生成数组遍历的方式
        //idea提供的
        //数组名.fori
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);

        }



    }
}
