package 手机求平均值练习题;

public class iPhoneTest {
    public static void main(String[] args) {
        //1.创建一个数组
        iphone[]arr=new iphone[3];
        //2.创建手机的对象
        iphone p11=new iphone("ihone15pro",8999,"黑色");
        iphone p22=new iphone("huaweimate60pro",8888,"蓝色");
        iphone p33=new iphone("xiaomi14pro",4999,"白色");
        //3.把手机对象添加给数组中
        arr[0]=p11;
        arr[1]=p22;
        arr[2]=p33;
        //4.获取三部手机的平均价格
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            //i索引 arr[ℹ️]元素
            iphone iphone=arr[i];
            iphone.getPrice();
            sum=sum+iphone.getPrice();
        }
        int avg=sum/arr.length;
        System.out.println(avg);
    }
}
