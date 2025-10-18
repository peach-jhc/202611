package 女友年纪练习题;

public class gfTest {
    public static void main(String[] args) {
        //1.定义数组存储女友对象
        gf[]arr = new gf[4];
        //2.创建女友
        gf n1 = new gf("keco",18,"练瑜伽","女");
        gf n2 = new gf("peach",20,"中国舞","女");
        gf n3 = new gf("coke",21,"芭蕾舞","女");
        gf n4 = new gf("rabbit",23,"健身","女");
        //3.将女友添加在数组里
        arr[0]=n1;
        arr[1]=n2;
        arr[2]=n3;
        arr[3]=n4;
        //4.求和
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            //i是索引 arr[i]是元素
            gf n=arr[i];
            sum=sum+n.getAge();
        }
        //5.求平均值
        double agv=(double)(sum)/arr.length;
        //6.统计年纪比平均值低的有几个,而且要打印他们的信息,且统计有几个
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            gf n=arr[i];
            if(n.getAge()<agv){
                System.out.println(arr[i]);
                count++;
            }
        }
        System.out.println("一共有"+count+"个女友小于你的女友的平均年纪");

    }
}
