package 各种排序;

public class 知识点10 {
    public static void main(String[] args) {
        //爬楼梯
        //小明喜欢爬楼梯,他有时候一次爬一个阶梯,有时候一次两次,如果有20个台阶,小明一共有好多种爬法呢?
        //1层:1种
        //2层:2种
        //3层:3种
        //4层:5种    //4 1 1 1 1,  112, 22, 211, 121
        //规律:斐波那契数列
        //解法:递归 还有 循环数列
        System.out.println(method(20));
    }
    public static int method(int num){
        if (num ==1){return 1;}
        if (num ==2){return 2;}
        return method(num-1) + method(num-2);
    }
}
