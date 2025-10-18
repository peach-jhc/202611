package 插入排序;

public class 知识点10 {
    public static void main(String[] args) {
        //插入排序
        //核心:将0-n视为有序 然后n+1~arr.length-1视为无序
        //挨着挨着遍历无序的 再从有序的右边比较插入 如果数据一样插在右边

        int[]arr={3,44,38,5,47,15,36,26,27,2,46,4,19,50,49};
        //1.找到无序的那一组数据从哪个索引开始 2索引
        int startIndex=-1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >arr[i+1]){
                System.out.println(i);
                //表示有序的那一组数据到1索引就结束了
                startIndex=i+1;break;//这里就得到了无序那组的开始索引
            }
        }
        //.2.遍历无序的那一组startIndex开始到arr.length结束
        for (int i = startIndex; i < arr.length; i++) {
           int j=i;
            //3.将无序这一组插入到有序那一组
           while(j>0&&arr[j]<arr[j-1]){
               //交换位置
               int temp=arr[j];
               arr[j]=arr[j-1];
               arr[j-1]=temp;
               j--;
           }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }



    }
}
