package 基本查找;

import java.util.ArrayList;

public class 知识点3 {
    public static void main(String[] args) {
        //练习
        //定义一个方法查找基本元素,查询某个元素在数组中的索引
        //返回这个元素在数组所有的索引位置
        int[]arr = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};
        int x=1;
        System.out.println(BasicSearch(arr, x));


    }
    public static ArrayList<Integer> BasicSearch(int[]arr,int x){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                list.add(i);
            }
        }return list;
    }
}
