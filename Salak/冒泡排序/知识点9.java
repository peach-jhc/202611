package 冒泡排序;

public class 知识点9 {
    public static void main(String[] args) {
        //选择排序:从0索引开始,拿着每个索引上的元素跟后面的元素依次比较,小的放前面,以此类推
        //和冒泡排序差不多的

        //1.定义数组!
        int[] arr = {2, 4, 5, 3, 1,};
        //2.第一轮
        //0索引开始,和后面一一比较
        /*for (int i = 0+1; i < arr.length; i++) {
            //0索引和后面的比较
            if(arr[0]>arr[i]){
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;
            }

        }*/
        //外循环表示几轮
        //外循环i表示我拿着哪个索引去和后面的做比较
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                //内循环:每一轮我要干什么?
                //拿着i和后面的i交换数据的
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
