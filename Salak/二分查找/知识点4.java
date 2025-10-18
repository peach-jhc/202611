package 二分查找;

public class 知识点4 {
    public static void main(String[] args) {
        //二分查找
        //前提:数组中数据必须是有序的
        //核心:每次排除一半的查找范围

        //min和max表示0和最大索引 min表示(min+max)/2取整数
        //如果要查找的在左边min不变max的原min-1
        //在右边 反之
        int[]arr={0,1,2,3,4,5,6,7,8,9,10};
        System.out.println(BinarySearch(arr, 0));
        //优势:提前查找效率
        //条件:数据必须是有序的
        //过程必须知道哦

    }
    public static int BinarySearch(int[]arr, int target){
                   int min=0;int max=arr.length-1;
                  while(true){
                      if(min>max){return -1;}
                      //如果没结束 就去找数据
                      int mid=(min+max)/2;
                      if(arr[mid]==target){return mid;}
                      if(arr[mid]<target){min=mid+1;}
                      if(arr[mid]>target){max=mid-1;}
                  }
        }
    }

