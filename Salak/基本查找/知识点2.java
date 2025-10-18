package 基本查找;

public class 知识点2 {
    public static void main(String[] args) {
        //基本查找 也叫顺序查找
        //核心:从0索引开始往后查找
        int[]arr={1,2,3,4,5,6,7,8,9};
        int x=7;
        System.out.println(BasicSearch(arr, x));


    }
    //需求 在1,2,3,4,5,6,7,8,9,10里面找到7
    public static boolean BasicSearch(int[]arr, int target){
        for (int i = 0; i < arr.length; i++) {
            if(target == arr[i]){return true;}
        }
        return false;
    }
}
