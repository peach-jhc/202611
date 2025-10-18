public class        数组的内存图哈哈哈 {
    public static void main(String[] args) {
        //栈:方法运行时使用的内存,比如main方法,进行方法栈中执行
        //堆:存储对象或者数组,new创建的,都存储在堆堆内存
        /*对new做解释:1.只要看见new一定是再堆里开辟了一个小空间
        2.如果new了好多次,那么就是开辟了好多个小空间,是独立的
         */
        //方法区:存储可以运行的class文件
        //本地方法区:jvm在使用操作系统功能的时候时候.和我们开发无关
        //寄存器:给cpu使用,和我们开发无关


        //两个数组指向同一个空间图
        int[]arr1 =new int[] {1,2,3,4,5,6,7,8,9};//有new 就像堆里开辟了空间
        int[] arr2 = arr1;//没new 没开辟空间哈哈哈哈,只是把arr1地址值给他了
        System.out.println(arr1[0]);//1
        System.out.println(arr2[8]);//9
        arr2[8]=77177;
        System.out.println(arr2[8]);//77177
        System.out.println(arr1[8]);//77177
        /*结论:当两个数组指向同一个小空间的时候,如果一个数组对小空间的值做了修改
        那么其他数组再次访问时,结果是修改了的值*/

    }
}
