public class 练习题数组最大值 {
    public static void main(String[] args) {
        //需求:设计一个方法求数组最大值,且将最大值返回
        int[]arr = {1,52,55,66,99,47,9,2,6,5,5,561,54165,1561};
        int max =printArrayMax(arr);
        System.out.println(max);

    }
    //我需要干嘛? 设计一个方法求最大值,且将最大值返回
    //我需要什么? 数组 且求他最大值
    //结果需要返回吗? 需要
    public static int printArrayMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max=arr[i];
            }


        }
        return max;
    }

}
