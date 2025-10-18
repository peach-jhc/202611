package 练习题;

public class 综合练习4 {
    public static void main(String[] args) {
        //需求:把一个数组复制到另一个数组里面

        //12345
        //12345
        //分析:定义一个老数组 存储一些元素
        //定义一个新数组 长度和老数组一样
        //便利老数组得到老数组的每一个元素
        //然后存在每一个新数组

        int[]arr={1,2,3,4,5,6,7,8,9};
        int[]aii=new int[9];
        for (int i = 0; i < arr.length; i++) {
            aii[i]=arr[i];
        }
        for (int i = 0; i < aii.length; i++) {
            System.out.print(aii[i]);

        }//非常轻松的完成了它
    }
}
