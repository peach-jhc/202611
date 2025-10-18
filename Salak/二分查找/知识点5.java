package 二分查找;

public class 知识点5 {
    public static void main(String[] args) {
        //二分查找的改进
        //1.mid=min+[(key-arr[min])/(arr[max]-arr[min])]*(max-min)

        //2.mid=min+黄金切割点左边长度(约0.618)-1

        //相同点:通过不断缩小范围来查找数据
        //不同点:计算mid方式不同
        //二分查找:mid=(min+max)/2
        //插值查找:mid=min+[(key-arr[min])/(arr[max]-arr[min])]*(max-min)
        //要求数据分布均匀
        //斐波那契查找:mid=min+黄金切割点左边长度(约0.618)-1
    }   //要求根据黄金分割点招mid位置
}
