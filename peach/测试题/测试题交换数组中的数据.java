package 测试题;

public class 测试题交换数组中的数据 {
    public static void main(String[] args) {
        //定义一个数据存储12345
        //交换前12345
        //交换了54321

        //首先学会交换 a=10,b=20 互换

        int a=10;
        int b=20;
        int temp=a;//把a的值给temp了
        a=b;//把b的值给a了,a原来的值就 覆盖了
        b=temp;//因为把a的值给temp了,所以temp就是a的值 再把a的值赋给b b原来就 覆盖了
        System.out.println(a);//打印a a原来是a因为b赋值给a了所以a打印出来就是b的值
        System.out.println(b);//打印b b原来是b 因为temp赋值给b所以是temp的值 因为temp的值是原来的a 所以打印原来a的值

        //将0索引的值和最大索引的值交换
        //利用第三方
        int []arr={1,2,3,4,5,};
        for (int i = 0,j=  arr.length-1;i<j; i++,j--) {
            int suv=arr[i];
            arr[i]=arr[j];
            arr[j]=suv;


        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println( arr[i]);
        }


}



        }


