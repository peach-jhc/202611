package 测试题;

public class 测试题遍历数组且求和 {
    public static void main(String[] args) {
        //定义一个数组 存储1 2 3 4 5
        //遍历得到每个元素 且求和
        int []arr={1,2,3,4,5,};
        int number=0;//求和变量

        for (int i = 0; i < arr.length; i++) {

            number=number+arr[i];


        }
        System.out.println("数组和为"+number);
    }
}
