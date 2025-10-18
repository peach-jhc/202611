package 测试题;

public class 测试题数组便利 {
    public static void main(String[] args) {
        //设计一个方法用于数组便利,要求便利结果在一行上
        //1.定义数组
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        //2.调用方法
        printArray(arr);
    }
    //定义一个便利方法
    //我要干嘛?  便利数组
    //需要什么? 数组
    //方法的调用处是否需要继续使用结果? 不需要
    public static void printArray(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1){
                System.out.print(arr[i]);
            }else{
                System.out.print(arr[i]+",");
            }


        }
        System.out.print("}");
    }

}
