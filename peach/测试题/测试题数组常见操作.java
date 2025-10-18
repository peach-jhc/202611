package 测试题;

public class 测试题数组常见操作 {
    public static void main(String[] args) {
        //求随机数组的最大值且打印出来
        int[]arr={33,5,22,44,55,};
        int mac=arr[0];//mac的值必须是arr[]中的值

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<mac){mac=arr[i];}
            //循环条件可以改写成和arr[1]做比较 这样程序少运行一次(我没改)
            }
        System.out.println(mac+"最小");

        }
    }

