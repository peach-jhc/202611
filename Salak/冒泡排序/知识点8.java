package 冒泡排序;

public class 知识点8 {
    public static void main(String[] args) {
        //冒泡排序:相邻的数据两两比较,小的放前面,大的放后面
        //核心思想:第一轮结束,最大值确定在最右边 后面以此类推 执行N-1次

        int[]arr = {2,4,5,3,1};
        //外循环轮次
        for (int i = 0; i < arr.length-1; i++) {
            //内循环交换
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
















    }
}
