package 测试题;

public class 测试题二维数组 {
    public static void main(String[] args) {
        //每个季度营业额如下:226644   773388   254565   116699
        //要求计算每个季度的营业额和全年营业额

        //定义四个一位数组,再放入二维数组
        int[][] yearArrArr = {
                {22,66,44},
                {77,33,88},
                {25,45,65},
                {11,66,99}
        };
        //2.遍历每个数组,得到每个一维数组且求和
        int yearSum = 0;
        for (int i = 0; i < yearArrArr.length; i++) {
            //i:二维数组的索引
            //yearArrArr[i]:二维数组的每个元素(一堆数组)
            int[] year = yearArrArr[i];
            int sum=getSum(year);
            System.out.println("第"+(i+1)+"个季度的总营业额"+sum);
            yearSum+=sum;
        }
        System.out.println("全年的总营业额为"+yearSum);

    }
    //定义一个方法:记录每个季度的营业额
    public static int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
