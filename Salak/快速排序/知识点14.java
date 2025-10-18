package 快速排序;

import java.util.Random;

public class 知识点14 {
    public static void main(String[] args) {
        //快速排序:把0索引的数作为基准数,移动start和end,比基准数大的在右边 反之
       int[] arr = {6, 1, 2, 7, 9, 3, 4, 5, 10, 8};
       //int []arr = new int[1000];
        //Random rand = new Random();


        /*for (int i = 0; i < arr.length; i++) {
           arr[i]= rand.nextInt(0,10000);
        }*/
        long start = System.currentTimeMillis();
        quickSort(arr, 0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        long end = System.currentTimeMillis();
        System.out.println(end-start+"ms");


    }

    //三个形参:数组,start,end
    public static void quickSort(int[] arr, int i, int j) {
        //定义两个变量记录查找范围
        int start = i;
        int end = j;

        if (start > end) {
            //递归出口
            return;
        }
        //记录基准数
        int baseNuber = arr[i];
        //利用循环找到要交换的数字
        while (start != end) {
            //1.利用end从后往前找基准数小的数字
            while (true) {
                if (end <= start || arr[end] < baseNuber) {
                    break;
                }
                end--;
            }
            //2.利用start从前往后找到比基准数大的数字
            while (true) {
                if (end <= start || arr[start] > baseNuber) {
                    break;
                }
                start++;
            }
            //3.交换他们
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

        }
        //上面的循环就结束了,那么start和end指向了同一个元素了,
        //表示找到了基准数在数组应存入的位置
        //表示基准数归位:用数组中第一个元素和start和end指向的位置交换
        int temp = arr[i];
        arr[i] = arr[start];
        arr[start] = temp;

        //确定6左边的范围,重复刚才的事情
        quickSort(arr, i, start-1);
        //确定6右边边的范围,重复刚才的事情
        quickSort(arr, start+1, j);

    }
}
