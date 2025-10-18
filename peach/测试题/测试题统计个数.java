package 测试题;

public class 测试题统计个数 {
    public static void main(String[] args) {
        //定义一个数组存储1-10
        //遍历每个元素,统计有好多个能被3整除
        int[]arr={1,2,3,4,5,6,7,8,9,10};
        int number=0;
        for (int i = 0; i < arr.length; i++) {
            int x=arr[i];
            if(x%3==0){number=number+1;};

        }
        System.out.println("数组里有"+number+"能被3整除");
    }
}
