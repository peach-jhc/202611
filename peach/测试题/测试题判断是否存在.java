package 测试题;

public class 测试题判断是否存在 {
    public static void main(String[] args) {
         //定义一个方法判断数组的某个数是否存在,将结果返回给调用处
        //1.定义数组
        //2.判断是否存在
        int[]arr={651,151,154,15,15,16,5,11,51,51,5,15};
         boolean flag=yesOrNo(arr,15);
        System.out.println(flag);
    }
    //我需要干嘛? 定义一个方法判断数组的某个数是否存在,将结果返回给调用处
    //我需要什么? 一个数组 一个数字
    //结果需要返回调用处吗? 需要ture false
    public static boolean yesOrNo(int[]arr,int x) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==x){
                return true;
            }

        }
        //只有当所有数字比较完毕,才能定论这个数字不存在这个数组
        return false;

    }

}
//return break 关键字的区别
//return:跟循环没什么关系,和方法有关,表示1.结束方法   2.返回值
//           如果方法执行到了return,那么表示整个方法全结束了里面的循环也没
//break和方法无关,和循环或者swith有关
